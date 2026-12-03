# CampusConnect

## Table of Contents
- App Overview
- Product Spec
- Wireframes
- Digital Wireframes
- Interactive Prototype
- Build Notes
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
- **Scope:** The first version will include university selection, event browsing, organization discovery, event details, and search. Additional features may include saved events, announcements, a campus map, and student profiles.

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
   - Search results update based on the entered keyword.

5. **Select a University**
   - Students can search for and select their college or university.
   - The selected university determines which campus information is displayed.

### Optional / Stretch Features

1. **Save Favorite Events and Organizations**
   - Students can save events and organizations to view later.

2. **Campus Announcements**
   - Students can view important announcements and updates.

3. **Campus Map and Locations**
   - Students can view campus locations associated with events and activities.

4. **Student Profile**
   - Students can create a basic profile and manage their selected university.

## Chosen APIs

1. **HipoLabs Universities API**
   - Used to search for and display colleges and universities.
   - Allows students to find their university during setup.
   - Example endpoint: `http://universities.hipolabs.com/search?name=`

2. **Ticketmaster Discovery API**
   - Used to retrieve public events.
   - Supports event searching and retrieving individual event details.
   - Requires a developer API key.
   - Example endpoint: `https://app.ticketmaster.com/discovery/v2/events.json`

3. **Local Sample Data**
   - Used to demonstrate student organizations and campus announcements.
   - Sample data allows the app to display campus information without requiring special API access from every university.

## User Interaction

1. When students open CampusConnect for the first time, they will be prompted to select their college or university.
2. After selecting a university, students will enter the Home screen.
3. Students can use the bottom navigation bar to move between Home, Events, Organizations, Saved, and Profile.
4. On the Events screen, students can browse upcoming events and search for specific activities.
5. Selecting an event opens an Event Details screen with additional information.
6. On the Organizations screen, students can browse and search for student organizations.
7. Students can save events and organizations to their Saved screen.
8. Students can use the Profile screen to view or change their selected university.

# Wireframes

The initial low-fidelity wireframes will include the following screens:

1. University Selection Screen
2. Home Screen
3. Events Screen
4. Event Details Screen
5. Organizations Screen
6. Saved Screen
7. Profile Screen
![CampusConnect Mobile App Wireframes](CampusConnect%20Mobile%20App%20Wireframes.png)

# Digital Wireframes

![CampusConnect Digital Mockups](CampusConnect%20Digital%20Mockups.png)

# Interactive Prototype

![CampusConnect Prototype](CampusConnect%20App%20Flow%20Animation.gif)

# Build Notes

- The application will be developed using Android Studio.
- Kotlin will be used as the primary programming language.
- API requests will retrieve university and public event information.
- Sample local data will be used for student organizations and announcements.
- The app will use a bottom navigation layout to make the main features easy to access.
- The first version will prioritize the required features before adding optional features.

# License

Copyright 2026 CampusConnect. All rights reserved.


## Milestone 2 Progress

### Completed Features
- [x] University selection
- [x] Event details
- [x] Search events and organizations
- [x] Home, Events, and Clubs navigation
- [x] Student profile with local saving

### Build Progress Videos

1. [Build Progress Video 1](https://www.loom.com/share/8a72ea56c2be45a2ba3681f57e65c2b0)

2. [Build Progress Video 2](https://www.loom.com/share/67a001bcd8c94664a21825c3083b583b)

### Future Improvements
- [ ] Functional saved favorites
- [ ] Live API integration
