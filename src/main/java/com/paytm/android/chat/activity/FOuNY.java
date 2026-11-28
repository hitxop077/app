package com.paytm.android.chat.activity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class FOuNY {
    public static void aXYSYCVY(ChatSearchActivity chatSearchActivity, com.paytm.android.chat.contact.GU39Hcg gU39Hcg) {
        chatSearchActivity.contactsManager = gU39Hcg;
    }

    public static void eLbhX59K(ChatSearchActivity chatSearchActivity, com.paytm.android.chat.GU39Hcg gU39Hcg) {
        chatSearchActivity.genericChatInteractionHelper = gU39Hcg;
    }

    public static void eszJ2B0a(ChatSearchActivity chatSearchActivity, R2.N1vNRFSd n1vNRFSd) {
        chatSearchActivity.analyticsManager = n1vNRFSd;
    }

    public static void ivfTYNl(ChatSearchActivity chatSearchActivity, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR) {
        chatSearchActivity.sharedPrefs = mY3jR;
    }

    public static void osx7Pl0E(ChatSearchActivity chatSearchActivity, com.paytm.android.chat.managers.syncing.MY3jR mY3jR) {
        chatSearchActivity.syncManager = mY3jR;
    }

    public static void zDWsfFRp(ChatSearchActivity chatSearchActivity, S2.MY3jR mY3jR) {
        chatSearchActivity.sessionManager = mY3jR;
    }
}
