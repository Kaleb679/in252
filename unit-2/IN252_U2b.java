/*
    IN252_U2M2.java
    Unit 2 Assignment: Using Conditional Logic in Artificial Intelligence (AI) Applications
    Author: Kaleb Franken
    Date: NOV 1st

    Course: IN252 – Introduction to Programming Concepts
    Purpose: Demonstrate conditional logic through AI-related decision-making examples.
*/

import java.util.Scanner;

public class IN252_U2b {

   public static void main(String[] args) {
    
      Scanner scanner = new Scanner(System.in);
   
      //*********************************************************
      //****Assignment 2 Section 1 - AI Decision Systems
      //*********************************************************
      System.out.println("\nSection 1: Sentiment Analysis Comparisons");
      System.out.print("Enter first sentiment score (-100 to 100): ");
      int sentiment1 = scanner.nextInt();
      System.out.print("Enter second sentiment score (-100 to 100): ");
      int sentiment2 = scanner.nextInt();

      // Using independent if statements to compare sentiment scores
      if (sentiment1 == sentiment2)
         System.out.println("Text A (score: " + sentiment1 + ") and Text B (score: " + sentiment2 + ") have equal sentiment.");

      if (sentiment1 != sentiment2)
         System.out.println(sentiment1 + " != " + sentiment2);

      if (sentiment1 > sentiment2)
         System.out.println("Text A (score: " + sentiment1 + ") is more positive than Text B (score: " + sentiment2 + ").");

      if (sentiment1 < sentiment2)
         System.out.println("Text B (score: " + sentiment2 + ") is more positive than Text A (score: " + sentiment1 + ").");

      if (sentiment1 >= sentiment2)
         System.out.println(sentiment1 + " >= " + sentiment2);

      if (sentiment1 <= sentiment2)
         System.out.println(sentiment1 + " <= " + sentiment2);

      /*
         AI Context:
         
         Sentiment analysis systems evaluate text polarity
         Conditional comparisons like these help the AI determine which text
         expresses stronger positi vity, negativity, or neutrality.
      */

      //*********************************************************
      //****Assignment 2 Section 2 - AI Decision Systems
      //*********************************************************
      System.out.println("\nSection 2: Image Classification Confidence");
      System.out.print("Enter classification confidence (0-100): ");
      int confidence = scanner.nextInt();

      if (confidence >= 70) {
         System.out.println("Classification confidence sufficient for automated decision.");
      } else {
         System.out.println("Human review required due to low confidence.");
      }

      /*
         AI Context:
         Image classification models rely on confidence thresholds to decide
         whether results are strong enough for automation or require human oversight.
         This if-else structure mirrors real AI decision thresholds.
      */

      //*********************************************************
      //****Assignment 2 Section 3 - AI Decision Systems
      //*********************************************************
      System.out.println("\nSection 3: ML Model Selection");
      System.out.print("Enter ML algorithm number (1-12): ");
      int algorithmNumber = scanner.nextInt();

      if (algorithmNumber >= 1 && algorithmNumber <= 3) {
         System.out.println("Category: Supervised Learning");
         if (algorithmNumber == 1)
            System.out.println("Algorithm: Decision Tree\nCommon use case: Classification and regression tasks.");
         else if (algorithmNumber == 2)
            System.out.println("Algorithm: Support Vector Machine (SVM)\nCommon use case: Image recognition and anomaly detection.");
         else
            System.out.println("Algorithm: k-Nearest Neighbors (kNN)\nCommon use case: Recommendation systems and pattern recognition.");
      } 
      else if (algorithmNumber >= 4 && algorithmNumber <= 6) {
         System.out.println("Category: Unsupervised Learning");
         if (algorithmNumber == 4)
            System.out.println("Algorithm: K-Means Clustering\nCommon use case: Market segmentation and anomaly detection.");
         else if (algorithmNumber == 5)
            System.out.println("Algorithm: Principal Component Analysis (PCA)\nCommon use case: Dimensionality reduction and visualization.");
         else
            System.out.println("Algorithm: Hierarchical Clustering\nCommon use case: Genetic data and taxonomy analysis.");
      } 
      else if (algorithmNumber >= 7 && algorithmNumber <= 9) {
         System.out.println("Category: Reinforcement Learning");
         if (algorithmNumber == 7)
            System.out.println("Algorithm: Q-Learning\nCommon use case: Game AI and robotics control.");
         else if (algorithmNumber == 8)
            System.out.println("Algorithm: SARSA\nCommon use case: Adaptive control systems.");
         else
            System.out.println("Algorithm: Deep Q-Network (DQN)\nCommon use case: Autonomous driving and dynamic environments.");
      } 
      else if (algorithmNumber >= 10 && algorithmNumber <= 12) {
         System.out.println("Category: Deep Learning");
         if (algorithmNumber == 10)
            System.out.println("Algorithm: Convolutional Neural Network (CNN)\nCommon use case: Image and video recognition.");
         else if (algorithmNumber == 11)
            System.out.println("Algorithm: Recurrent Neural Network (RNN)\nCommon use case: Text analysis and time series forecasting.");
         else
            System.out.println("Algorithm: Transformer\nCommon use case: Natural language processing and generative AI.");
      } 
      else {
         System.out.println("Invalid input. Please enter a number between 1 and 12.");
      }

      /*
         In real AI workflows, model selection 9is only guided by data and performance metrics.
         if-else-if structures simulate that choice by assigning algorithm categories
         based on user input, mirroring decision pipelines in ML systems.
      */

      //*********************************************************
      //****Assignment 2 Section 4 - AI Decision Systems
      //*********************************************************
      System.out.println("\nSection 4: Neural Network Layer Types");
      System.out.print("Enter neural network layer type (1-7): ");
      int layerType = scanner.nextInt();

      switch (layerType) {
         case 1:
            System.out.println("Layer Type: Input Layer");
            System.out.println("Used for: Receiving raw data into the neural network.");
            break;
         case 2:
            System.out.println("Layer Type: Convolutional Layer");
            System.out.println("Used for: Feature extraction in image processing.");
            break;
         case 3:
            System.out.println("Layer Type: Pooling Layer");
            System.out.println("Used for: Downsampling to reduce data dimensionality.");
            break;
         case 4:
            System.out.println("Layer Type: Dense Layer");
            System.out.println("Used for: Decision making through fully connected neurons.");
            break;
         case 5:
            System.out.println("Layer Type: Dropout Layer");
            System.out.println("Used for: Preventing overfitting by deactivating random neurons.");
            break;
         case 6:
            System.out.println("Layer Type: Activation Layer");
            System.out.println("Used for: Introducing non-linearity for complex pattern learning.");
            break;
         case 7:
            System.out.println("Layer Type: Output Layer");
            System.out.println("Used for: Producing final predictions or classifications.");
            break;
         default:
            System.out.println("Invalid input. Please enter a number between 1 and 7.");
      }

      /*
         The switch statement reflects layer configuration logic in deep learning,
         numbers work to identify keys that correspond to the layer definitions during model construction.
      */

      scanner.close();
      System.out.println("\n--- End of Program ---");
   }
}