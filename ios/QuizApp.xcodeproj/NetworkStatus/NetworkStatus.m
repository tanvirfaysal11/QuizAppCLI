#import "NetworkStatus.h"
#import <React/RCTLog.h>
#import <SystemConfiguration/SystemConfiguration.h>
#import <Network/Network.h>

@implementation NetworkStatus

// Export the module to React Native
RCT_EXPORT_MODULE();

// Method to check online status
RCT_REMAP_METHOD(isOnline,
                 resolver:(RCTPromiseResolveBlock)resolve
                 rejecter:(RCTPromiseRejectBlock)reject)
{
  // For iOS 12+ using NWPathMonitor
  if (@available(iOS 12.0, *)) {
      nw_path_monitor_t monitor = nw_path_monitor_create();
      nw_path_monitor_set_queue(monitor, dispatch_get_main_queue());
      nw_path_monitor_set_update_handler(monitor, ^(nw_path_t  _Nonnull path) {
          BOOL isConnected = nw_path_get_status(path) == nw_path_status_satisfied;
          resolve(@(isConnected));
      });
      nw_path_monitor_start(monitor);
  } else {
      // Fallback for iOS <12
      SCNetworkReachabilityFlags flags;
      SCNetworkReachabilityRef address;
      address = SCNetworkReachabilityCreateWithName(NULL, "www.google.com");
      if (SCNetworkReachabilityGetFlags(address, &flags)) {
          BOOL isConnected = (flags & kSCNetworkReachabilityFlagsReachable) && !(flags & kSCNetworkReachabilityFlagsConnectionRequired);
          resolve(@(isConnected));
      } else {
          resolve(@NO);
      }
      if (address) CFRelease(address);
  }
}

@end
