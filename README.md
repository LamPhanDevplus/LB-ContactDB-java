# Contact Database Android App

An Android application for managing contacts with profile images/avatars stored in the `/res/drawable` folder.

## Features

- **Contact Management**: Add, edit, and delete contacts
- **Profile Avatars**: Assign colorful avatar images to each contact
- **SQLite Database**: Persistent storage for all contact information
- **RecyclerView**: Efficient display of contact list with avatars
- **Material Design**: Modern UI with Material Design components

## Project Structure

### Java Classes

1. **Contact.java** - Model class representing a contact
   - Fields: id, name, phoneNumber, email, avatarResourceId
   - Getters and setters for all fields

2. **ContactDatabase.java** - SQLite database helper
   - CRUD operations for contacts
   - Methods: addContact(), getAllContacts(), updateContact(), deleteContact(), getContact()

3. **ContactAdapter.java** - RecyclerView adapter
   - Displays contacts in a list with avatars
   - Handles click and long-click events

4. **MainActivity.java** - Main activity
   - Displays contact list using RecyclerView
   - Floating Action Button to add new contacts
   - Dialog for adding/editing contacts with avatar picker

### Layouts

1. **activity_main.xml** - Main screen layout
   - RecyclerView for contact list
   - FloatingActionButton for adding contacts

2. **item_contact.xml** - Individual contact item layout
   - Circular avatar image
   - Contact name, phone, and email fields
   - MaterialCardView for modern appearance

3. **dialog_add_contact.xml** - Dialog for adding/editing contacts
   - Avatar preview with tap-to-change functionality
   - Input fields for name, phone, and email

### Avatar Resources

Located in `/app/src/main/res/drawable/`:
- **avatar_1.xml** - Purple avatar
- **avatar_2.xml** - Blue avatar
- **avatar_3.xml** - Green avatar
- **avatar_4.xml** - Orange avatar
- **avatar_5.xml** - Red avatar
- **avatar_default.xml** - Gray default avatar

All avatars are vector drawables with a simple person icon design.

## How to Use

1. **Launch the app** - The app opens with sample contacts pre-populated
2. **Add a contact** - Tap the floating action button (+)
   - Tap the avatar to select from available options
   - Enter name (required), phone, and email
   - Tap "Add" to save
3. **Edit a contact** - Tap on any contact in the list
   - Modify fields as needed
   - Change avatar by tapping the preview
   - Tap "Update" to save changes
4. **Delete a contact** - Long-press on a contact or use the "Delete" button in the edit dialog

## Dependencies

```gradle
- androidx.appcompat:appcompat:1.7.1
- com.google.android.material:material:1.13.0
- androidx.recyclerview:recyclerview:1.3.2
- androidx.coordinatorlayout:coordinatorlayout:1.2.0
```

## Database Schema

**Table: contacts**
- id (INTEGER PRIMARY KEY AUTOINCREMENT)
- name (TEXT)
- phone (TEXT)
- email (TEXT)
- avatar_resource_id (INTEGER)

## Technical Details

- **Min SDK**: 34
- **Target SDK**: 34
- **Language**: Java
- **Architecture**: Simple MVC pattern
- **Storage**: SQLite database for data, drawable resources for avatars

## Sample Contacts

The app includes 4 sample contacts on first launch:
1. John Doe - Purple avatar
2. Jane Smith - Blue avatar
3. Bob Johnson - Green avatar
4. Alice Williams - Orange avatar

## Future Enhancements

Potential improvements:
- Custom photo upload from gallery
- Contact search functionality
- Export/import contacts
- Contact groups/categories
- Call/SMS integration
- Contact sharing

