package com.paytm.android.chat.activity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class Kuh1mAB7 {
    public static void aXYSYCVY(APCChat aPCChat, R2.N1vNRFSd n1vNRFSd) {
        aPCChat.analyticsManager = n1vNRFSd;
    }

    public static void dUI84(APCChat aPCChat, com.paytm.android.chat.utils.notification.RFQ3AA8 rfq3aa8) {
        aPCChat.notificationManager = rfq3aa8;
    }

    public static void eLbhX59K(APCChat aPCChat, com.paytm.android.chat.usecase.prefetch.MY3jR mY3jR) {
        aPCChat.channelAndMessagePrefetchUseCase = mY3jR;
    }

    public static void eszJ2B0a(APCChat aPCChat, Q2.RFQ3AA8 rfq3aa8) {
        aPCChat.accessibilityManager = rfq3aa8;
    }

    public static void ivfTYNl(APCChat aPCChat, com.paytm.android.chat.contact.GU39Hcg gU39Hcg) {
        aPCChat.contactsManager = gU39Hcg;
    }

    public static void oZ7qYn(APCChat aPCChat, com.paytm.android.chat.usecase.SFMiYa sFMiYa) {
        aPCChat.reminderTooltipUseCase = sFMiYa;
    }

    public static void osx7Pl0E(APCChat aPCChat, com.paytm.android.chat.GU39Hcg gU39Hcg) {
        aPCChat.genericChatInteractionHelper = gU39Hcg;
    }

    public static void qLLw0g(APCChat aPCChat, com.paytm.android.chat.managers.syncing.MY3jR mY3jR) {
        aPCChat.syncManager = mY3jR;
    }

    public static void rjljd6i(APCChat aPCChat, S2.MY3jR mY3jR) {
        aPCChat.sessionManager = mY3jR;
    }

    public static void zDWsfFRp(APCChat aPCChat, com.paytm.android.chat.managers.messaging.RFQ3AA8 rfq3aa8) {
        aPCChat.chatMessagingService = rfq3aa8;
    }

    public static void zPJpxWz(APCChat aPCChat, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR) {
        aPCChat.sharedPref = mY3jR;
    }
}
