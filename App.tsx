import React from 'react';
import { NavigationContainer } from '@react-navigation/native';
import AppNavigator from './src/navigation/AppNavigator';
import { QuizProvider } from './src/context/QuizContext';
import { StatusBar, useColorScheme } from 'react-native';

export default function App() {
  const isDarkMode = useColorScheme() === 'dark';
  return (
    <QuizProvider>
      <NavigationContainer>
        <StatusBar barStyle={isDarkMode ? 'light-content' : 'dark-content'} />
        <AppNavigator />
      </NavigationContainer>
    </QuizProvider>
  );
}
