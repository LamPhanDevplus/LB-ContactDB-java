package com.example.contactdatabase;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.List;

public class MainActivity extends AppCompatActivity implements ContactAdapter.OnContactClickListener {
    private RecyclerView recyclerView;
    private ContactAdapter adapter;
    private ContactDatabase database;
    private FloatingActionButton fabAddContact;

    private int[] avatarOptions = {
            R.drawable.avatar_1,
            R.drawable.avatar_2,
            R.drawable.avatar_3,
            R.drawable.avatar_4,
            R.drawable.avatar_5,
            R.drawable.avatar_default
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        database = new ContactDatabase(this);

        recyclerView = findViewById(R.id.recyclerView);
        fabAddContact = findViewById(R.id.fabAddContact);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadContacts();

        fabAddContact.setOnClickListener(v -> showAddContactDialog());

        // Add some sample contacts if the database is empty
        if (adapter.getItemCount() == 0) {
            addSampleContacts();
            loadContacts();
        }
    }

    private void loadContacts() {
        List<Contact> contacts = database.getAllContacts();
        if (adapter == null) {
            adapter = new ContactAdapter(contacts, this);
            recyclerView.setAdapter(adapter);
        } else {
            adapter.updateContacts(contacts);
        }
    }

    private void showAddContactDialog() {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_contact, null);

        TextInputEditText nameInput = dialogView.findViewById(R.id.nameInput);
        TextInputEditText phoneInput = dialogView.findViewById(R.id.phoneInput);
        TextInputEditText emailInput = dialogView.findViewById(R.id.emailInput);

        final int[] selectedAvatar = {R.drawable.avatar_default};
        ImageView avatarPreview = dialogView.findViewById(R.id.avatarPreview);
        avatarPreview.setImageResource(selectedAvatar[0]);

        avatarPreview.setOnClickListener(v -> showAvatarPicker(avatarPreview, selectedAvatar));

        new AlertDialog.Builder(this)
                .setTitle("Add New Contact")
                .setView(dialogView)
                .setPositiveButton("Add", (dialog, which) -> {
                    String name = nameInput.getText().toString().trim();
                    String phone = phoneInput.getText().toString().trim();
                    String email = emailInput.getText().toString().trim();

                    if (!name.isEmpty()) {
                        Contact contact = new Contact(0, name, phone, email, selectedAvatar[0]);
                        database.addContact(contact);
                        loadContacts();
                        Toast.makeText(this, "Contact added", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(this, "Name is required", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showEditContactDialog(Contact contact) {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_contact, null);

        TextInputEditText nameInput = dialogView.findViewById(R.id.nameInput);
        TextInputEditText phoneInput = dialogView.findViewById(R.id.phoneInput);
        TextInputEditText emailInput = dialogView.findViewById(R.id.emailInput);
        ImageView avatarPreview = dialogView.findViewById(R.id.avatarPreview);

        nameInput.setText(contact.getName());
        phoneInput.setText(contact.getPhoneNumber());
        emailInput.setText(contact.getEmail());

        final int[] selectedAvatar = {contact.getAvatarResourceId()};
        avatarPreview.setImageResource(selectedAvatar[0]);

        avatarPreview.setOnClickListener(v -> showAvatarPicker(avatarPreview, selectedAvatar));

        new AlertDialog.Builder(this)
                .setTitle("Edit Contact")
                .setView(dialogView)
                .setPositiveButton("Update", (dialog, which) -> {
                    String name = nameInput.getText().toString().trim();
                    String phone = phoneInput.getText().toString().trim();
                    String email = emailInput.getText().toString().trim();

                    if (!name.isEmpty()) {
                        contact.setName(name);
                        contact.setPhoneNumber(phone);
                        contact.setEmail(email);
                        contact.setAvatarResourceId(selectedAvatar[0]);
                        database.updateContact(contact);
                        loadContacts();
                        Toast.makeText(this, "Contact updated", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(this, "Name is required", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .setNeutralButton("Delete", (dialog, which) -> {
                    database.deleteContact(contact.getId());
                    loadContacts();
                    Toast.makeText(this, "Contact deleted", Toast.LENGTH_SHORT).show();
                })
                .show();
    }

    private void showAvatarPicker(ImageView avatarPreview, int[] selectedAvatar) {
        String[] avatarNames = {"Avatar 1", "Avatar 2", "Avatar 3", "Avatar 4", "Avatar 5", "Default"};

        new AlertDialog.Builder(this)
                .setTitle("Choose Avatar")
                .setItems(avatarNames, (dialog, which) -> {
                    selectedAvatar[0] = avatarOptions[which];
                    avatarPreview.setImageResource(selectedAvatar[0]);
                })
                .show();
    }

    private void addSampleContacts() {
        database.addContact(new Contact(0, "John Doe", "+1234567890", "john@example.com", R.drawable.avatar_1));
        database.addContact(new Contact(0, "Jane Smith", "+0987654321", "jane@example.com", R.drawable.avatar_2));
        database.addContact(new Contact(0, "Bob Johnson", "+1122334455", "bob@example.com", R.drawable.avatar_3));
        database.addContact(new Contact(0, "Alice Williams", "+5544332211", "alice@example.com", R.drawable.avatar_4));
    }

    @Override
    public void onContactClick(Contact contact) {
        showEditContactDialog(contact);
    }

    @Override
    public void onContactLongClick(Contact contact) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Contact")
                .setMessage("Are you sure you want to delete " + contact.getName() + "?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    database.deleteContact(contact.getId());
                    loadContacts();
                    Toast.makeText(this, "Contact deleted", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        database.close();
    }
}
