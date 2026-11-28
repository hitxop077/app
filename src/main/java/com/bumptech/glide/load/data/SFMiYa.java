package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class SFMiYa extends Bv3FS {
    public static final UriMatcher zYD7SXW6;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        zYD7SXW6 = uriMatcher;
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/#/photo", 2);
        uriMatcher.addURI("com.android.contacts", "contacts/#", 3);
        uriMatcher.addURI("com.android.contacts", "contacts/#/display_photo", 4);
        uriMatcher.addURI("com.android.contacts", "phone_lookup/*", 5);
    }

    public SFMiYa(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    @Override // com.bumptech.glide.load.data.Bv3FS
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public InputStream ivfTYNl(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        InputStream inputStreamOZ7qYn = oZ7qYn(uri, contentResolver);
        if (inputStreamOZ7qYn != null) {
            return inputStreamOZ7qYn;
        }
        throw new FileNotFoundException("InputStream is null for " + uri);
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public Class eszJ2B0a() {
        return InputStream.class;
    }

    public final InputStream oZ7qYn(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        int iMatch = zYD7SXW6.match(uri);
        if (iMatch != 1) {
            if (iMatch == 3) {
                return rjljd6i(contentResolver, uri);
            }
            if (iMatch != 5) {
                return contentResolver.openInputStream(uri);
            }
        }
        Uri uriLookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uri);
        if (uriLookupContact != null) {
            return rjljd6i(contentResolver, uriLookupContact);
        }
        throw new FileNotFoundException("Contact cannot be found");
    }

    @Override // com.bumptech.glide.load.data.Bv3FS
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public void zDWsfFRp(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    public final InputStream rjljd6i(ContentResolver contentResolver, Uri uri) {
        return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri, true);
    }
}
