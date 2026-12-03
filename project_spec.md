# CampusConnect

## Table of Contents

- App Overview
- Product Spec
- User Features
- Chosen APIs
- User Interaction
- Wireframes
- Digital Wireframes
- Interactive Prototype
- Build Notes
- Milestone 2 Progress
- Future Improvements
- License

# App Overview

## Description

CampusConnect is a mobile application designed to help college students stay informed, involved, and connected with university communities. Students can discover upcoming events, explore student organizations, view campus announcements, and find activities happening at their universities.

The app is designed for students attending colleges and universities across the country. Its goal is to make campus involvement easier and help students build connections beyond the classroom.

## App Evaluation

- **Category:** Education / Social Networking
- **Mobile:** A mobile app makes it convenient for students to discover events and organizations wherever they are.
- **Story:** Students often miss campus activities because information is spread across different websites, social media accounts, and university platforms. CampusConnect brings important campus information together in one place.
- **Market:** College students at colleges and universities across the United States.
- **Habit:** Students can regularly check the app for upcoming events, announcements, and new organizations.
- **Scope:** The first version includes university selection, event browsing, organization discovery, event details, search, and student profiles. Additional features may include saved events, announcements, and a campus map.

# Product Spec

## User Features

### Required Features

1. **Browse Campus Events**
   - Students can view a list of upcoming events.
   - Events display basic information such as the event name, date, and location.

2. **Discover Student Organizations**
   - Students can browse a list of student clubs and organizations.
   - Organizations display their names, descriptions, and categories.

3. **View Event Details**
   - Students can select an event to view more information.
   - Details include the event description, date, time, and location.

4. **Search Events and Organizations**
   - Students can search for specific events or organizations.
   - Search functionality filters the events and organizations displayed on the Home screen.

5. **Select a University**
   - Students can select their college or university.
   - The selected university can be used to determine which campus information is displayed.

### Optional / Stretch Features

1. **Save Favorite Events and Organizations**
   - Students can save events and organizations to view later.

2. **Campus Announcements**
   - Students can view important announcements and updates.

3. **Campus Map and Locations**
   - Students can view campus locations associated with events and activities.

4. **Student Profile**
   - Students can create a basic profile and manage their personal information.

## Chosen APIs

1. **HipoLabs Universities API**
   - Intended to search for and display colleges and universities.
   - Example endpoint: `http://universities.hipolabs.com/search?name=`

2. **Ticketmaster Discovery API**
   - Intended to retrieve public events.
   - Supports event searching and retrieving individual event details.
   - Requires a developer API key.
   - Example endpoint: `https://app.ticketmaster.com/discovery/v2/events.json`

3. **Local Sample Data**
   - Used to demonstrate student organizations and campus information.
   - Sample data allows the app to display information without requiring special API access from every university.

# User Interaction

1. Students open CampusConnect and access the Home screen.
2. Students can select their college or university.
3. Students use the bottom navigation bar to move between Home, Events, Clubs, Saved, and Profile.
4. On the Events screen, students can browse upcoming events.
5. Selecting an event opens an Event Details dialog with additional information.
6. On the Clubs screen, students can browse student organizations.
7. The Home screen search bar filters the displayed event and organization cards.
8. Students can enter and save personal information through the Profile screen.

# Wireframes

The initial low-fidelity wireframes include the following screens:

1. University Selection Screen
2. Home Screen
3. Events Screen
4. Event Details Screen
5. Organizations Screen
6. Saved Screen
7. Profile Screen

[CampusConnect Mobile App Wireframes](https://github.com/CampusConnect-Team/CampusConnect/blob/main/CampusConnect%20Mobile%20App%20Wireframes.png)

# Digital Wireframes

[CampusConnect Digital Mockups](https://github.com/CampusConnect-Team/CampusConnect/blob/main/CampusConnect%20Digital%20Mockups.png)

# Interactive Prototype

[CampusConnect App Flow Animation](https://github.com/CampusConnect-Team/CampusConnect/blob/main/CampusConnect%20App%20Flow%20Animation.gif)

# Build Notes

- The application was developed using Android Studio.
- Kotlin is used as the primary programming language.
- XML is used for the app layout.
- Gradle is used for project configuration and building.
- SharedPreferences is used to save profile information locally.
- The app uses a bottom navigation layout to access its main screens.
- Sample data is used to demonstrate events and student organizations.

# Milestone 2 Progress

## Completed Features

### Required Features

- [x] Browse campus events.
- [x] Discover student organizations.
- [x] View event details.
- [x] Search events and organizations on the Home screen.
- [x] Select a university.
 
### Additional Implemented Features

- [x] Home, Events, Clubs, Saved, and Profile navigation.
- [x] Student profile with locally saved information using SharedPreferences.

### Features Still in Development

- [ ] Functional saved favorites.
- [ ] Live university and event API integration.
- [ ] Campus announcements.
- [ ] Campus map and locations.

## Build Progress Videos

**Build Progress Video 1**

[Watch Build Progress Video 1](https://www.loom.com/share/8a72ea56c2be45a2ba3681f57e65c2b0)

**Build Progress Video 2**

[Watch Build Progress Video 2](https://www.loom.com/share/67a001bcd8c94664a21825c3083b583b)

## App Demo Video

Watch our narrated demonstration of the CampusConnect Android application.

[![CampusConnect App Demo](https://www.loom.com/v1/videos/16fe4edd10534dd49872e84a7bc936fa/thumbnail.gif)](https://www.loom.com/share/16fe4edd10534dd49872e84a7bc936fa)

[Watch the Full CampusConnect App Demo](https://www.loom.com/share/16fe4edd10534dd49872e84a7bc936fa)

# Future Improvements

- Implement functional saved favorites.
- Integrate live university and event APIs.
- Expand university and organization information.
- Add campus announcements.
- Add campus maps and locations.
- Expand student profile functionality.
- Improve search functionality across the application.

# License

Copyright 2026 CampusConnect. All rights reserved.
