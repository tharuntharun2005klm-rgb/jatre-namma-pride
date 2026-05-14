# Project Plan

Jatre Namma Pride: A digital guide to village fairs (Jatras). It provides real-time event schedules, a Lost & Found board, parking/safety info, and cultural stories. It aims to organize traditional mass gatherings using modern tech, ensuring safety and cultural continuity.

## Project Brief

# Project Brief: Jatre Namma Pride

**Jatre Namma Pride** is a digital companion for village fairs (Jatras), bridging traditional cultural gatherings with modern safety and organizational tools. It ensures a seamless experience for devotees and visitors while preserving the rich heritage of local festivities.

## Features
1. **Real-time Event Schedule**: A dynamic timeline of rituals, processions, and cultural performances with live status updates.
2. **Digital Lost & Found Board**: A community-driven board for reporting and tracking lost items or coordinating help for missing persons in crowded environments.
3. **Interactive Parking & Safety Map**: Real-time information on available parking zones, medical camps, and emergency exit routes.
4. **Cultural Heritage Stories**: A curated digital archive of the Jatra's history, folklore, and local traditions to educate the younger generation.

## High-Level Technical Stack
- **Kotlin**: The primary language for modern, concise, and safe Android development.
- **Jetpack Compose**: For building a vibrant, Material Design 3-based UI with declarative components.
- **Jetpack Navigation 3**: A state-driven approach to manage app flow and deep linking.
- **Compose Material Adaptive**: To ensure the UI provides an optimal experience across smartphones, foldables, and tablets.
- **Kotlin Coroutines**: For handling asynchronous tasks like real-time schedule updates without blocking the main thread.
- **Retrofit & OkHttp**: For robust networking to fetch live event data and safety alerts.
- **Google Play Services Location**: To provide proximity-based parking and safety information.

## Implementation Steps

### Task_1_Foundation_Navigation_Theme: Set up the Material 3 theme with a vibrant, energetic color scheme, enable full edge-to-edge display, and implement the Navigation 3 architecture with the main screen structure (Home, Schedule, Map, Lost & Found).
- **Status:** COMPLETED
- **Updates:** Successfully set up Material 3 theme with a vibrant saffron and gold palette, enabled edge-to-edge display, and implemented Navigation 3 architecture using NavigationSuiteScaffold for adaptive navigation across different screen sizes. Created placeholder screens for Home, Schedule, Map, and Lost & Found. Created an adaptive app icon featuring a temple chariot.
- **Acceptance Criteria:**
  - Project builds successfully
  - Material 3 theme with vibrant colors is applied
  - Edge-to-edge display is functional
  - Navigation 3 correctly handles transitions between placeholder screens

### Task_2_Event_Schedule_Stories: Implement the Real-time Event Schedule screen with a dynamic timeline and the Cultural Heritage Stories screen using Jetpack Compose and Adaptive layouts for different screen sizes.
- **Status:** COMPLETED
- **Updates:** Implemented the Event Schedule screen with a vertical timeline and "LIVE NOW" highlighting. Developed the Cultural Stories screen using NavigableListDetailPaneScaffold for adaptive list-detail views. Created data models for events and stories with mock data. Updated minSdk to 26 for java.time support. maintained vibrant theme consistency.
- **Acceptance Criteria:**
  - Event schedule displays a timeline of rituals/performances
  - Cultural stories are displayed in a readable, adaptive layout
  - Data models for events and stories are implemented

### Task_3_LostFound_SafetyMap: Build the Digital Lost & Found community board and the Interactive Parking & Safety Map using Google Play Services Location for proximity-based info.
- **Status:** IN_PROGRESS
- **Updates:** Refining: Missing ACCESS_FINE_LOCATION permission in AndroidManifest.xml and startup jank reported by critic agent.
- **Acceptance Criteria:**
  - Lost & Found board allows viewing and reporting items
  - Interactive map displays parking and emergency routes
  - Location permissions are handled correctly

### Task_4_Final_Polish_Verification: Create an adaptive app icon, refine the UI to meet Material 3 high-fidelity standards, and perform a final run and verify to ensure stability and requirement alignment.
- **Status:** PENDING
- **Updates:** Waiting for Task 3 refinement.
- **Acceptance Criteria:**
  - Adaptive app icon is implemented
  - App does not crash during navigation or feature use
  - UI matches Material 3 guidelines and project brief
  - Final build passes and app is runnable

