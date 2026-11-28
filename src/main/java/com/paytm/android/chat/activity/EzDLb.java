package com.paytm.android.chat.activity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class EzDLb {
    public static void aXYSYCVY(GroupChannelActivity groupChannelActivity, com.paytm.android.chat.utils.notification.RFQ3AA8 rfq3aa8) {
        groupChannelActivity.notificationManager = rfq3aa8;
    }

    public static void eLbhX59K(GroupChannelActivity groupChannelActivity, com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8) {
        groupChannelActivity.repository = rfq3aa8;
    }

    public static void eszJ2B0a(GroupChannelActivity groupChannelActivity, com.paytm.android.chat.managers.connectivity.LNd998w lNd998w) {
        groupChannelActivity.nexusManager = lNd998w;
    }

    public static void ivfTYNl(GroupChannelActivity groupChannelActivity, com.paytm.android.chat.managers.syncing.MY3jR mY3jR) {
        groupChannelActivity.syncManager = mY3jR;
    }

    public static void zDWsfFRp(GroupChannelActivity groupChannelActivity, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR) {
        groupChannelActivity.sharedPrefs = mY3jR;
    }
}
