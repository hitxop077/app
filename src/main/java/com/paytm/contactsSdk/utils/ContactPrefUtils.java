package com.paytm.contactsSdk.utils;

import C6.AAnYcst;
import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u000bJ\u001f\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u000fJ\u001d\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001e\u0010\u001aJ\u0017\u0010!\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b \u0010\u001cJ\u001f\u0010#\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\"\u0010\u001aJ\u0017\u0010%\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b$\u0010\u001cJ\u0017\u0010(\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0018H\u0000¢\u0006\u0004\b)\u0010\u001aJ\u0017\u0010,\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b+\u0010\u001cJ\u001f\u0010.\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0018H\u0000¢\u0006\u0004\b-\u0010\u001aJ\u0017\u00100\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b/\u0010\u001cJ\u001f\u00102\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0018H\u0000¢\u0006\u0004\b1\u0010\u001aJ\u0017\u00104\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b3\u0010\u001cJ\u0017\u00106\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b5\u0010'R\u0014\u00107\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u00109\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b9\u00108R\u0014\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010=\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b=\u00108R\u0014\u0010>\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b>\u00108R\u0014\u0010?\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b?\u00108R\u0014\u0010@\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b@\u00108R\u0014\u0010A\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\bA\u00108R\u0014\u0010B\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\bB\u00108R\u0014\u0010C\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\bC\u00108R\u0014\u0010D\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\bD\u00108¨\u0006E"}, d2 = {"Lcom/paytm/contactsSdk/utils/ContactPrefUtils;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LC6/AAnYcst;", "getPref", "(Landroid/content/Context;)LC6/AAnYcst;", "", "getSyncStatus", "(Landroid/content/Context;)Z", "value", "", "setSyncStatus", "(Landroid/content/Context;Z)V", "", "getOldUserID", "(Landroid/content/Context;)Ljava/lang/String;", "getReSync", "data", "setOldUserID", "(Landroid/content/Context;Ljava/lang/String;)V", "setReSync", "", "setSearchTimeStamp", "(Landroid/content/Context;J)V", "getSearchTimeStamp", "(Landroid/content/Context;)J", "timestamp", "saveLastLocalAddUpdateContactSyncedTime$contacts_sdk_release", "saveLastLocalAddUpdateContactSyncedTime", "getLastLocalAddUpdateContactSyncedTime$contacts_sdk_release", "getLastLocalAddUpdateContactSyncedTime", "saveLastLocalDeleteContactSyncedTime$contacts_sdk_release", "saveLastLocalDeleteContactSyncedTime", "getLastLocalDeletedContactSyncedTime$contacts_sdk_release", "getLastLocalDeletedContactSyncedTime", "resetLastLocalAllContactSyncedTime$contacts_sdk_release", "(Landroid/content/Context;)V", "resetLastLocalAllContactSyncedTime", "saveHealthApiTimestamp$contacts_sdk_release", "saveHealthApiTimestamp", "getLastHealthApiTimestamp$contacts_sdk_release", "getLastHealthApiTimestamp", "saveLastSyncTimestampForProfile$contacts_sdk_release", "saveLastSyncTimestampForProfile", "getLastSyncTimeStampForProfile$contacts_sdk_release", "getLastSyncTimeStampForProfile", "setLastSyncForDeltaOnLaunch$contacts_sdk_release", "setLastSyncForDeltaOnLaunch", "getLastSyncForDeltaOnLaunch$contacts_sdk_release", "getLastSyncForDeltaOnLaunch", "resetAllTimestamps$contacts_sdk_release", "resetAllTimestamps", "OLD_USER_ID", "Ljava/lang/String;", "RE_SYNC", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "VERTICAL_ID", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "LOCAL_SYNC_STATUS", ContactPrefUtils.SEARCH_CONTACT_LAST_TIME_STAMP, "LAST_LOCAL_ADD_UPDATE_CONTACT_SYNCED_TIME", ContactPrefUtils.LAST_LOCAL_DELETE_CONTACT_SYNCED_TIME, ContactPrefUtils.HEALTH_API_LAST_TIME_STAMP, ContactPrefUtils.PROFILE_API_LAST_SYNC_TIME_STAMP, ContactPrefUtils.DELTA_LAUNCH_LAST_SYNC_TIME_STAMP, "SANITISED_PHONE_NUMBER", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ContactPrefUtils {
    private static final String DELTA_LAUNCH_LAST_SYNC_TIME_STAMP = "DELTA_LAUNCH_LAST_SYNC_TIME_STAMP";
    private static final String HEALTH_API_LAST_TIME_STAMP = "HEALTH_API_LAST_TIME_STAMP";
    private static final String LAST_LOCAL_ADD_UPDATE_CONTACT_SYNCED_TIME = "LAST_LOCAL_CONTACT_SYNCED_TIME";
    private static final String LAST_LOCAL_DELETE_CONTACT_SYNCED_TIME = "LAST_LOCAL_DELETE_CONTACT_SYNCED_TIME";
    private static final String LOCAL_SYNC_STATUS = "db_sync_status";
    public static final String OLD_USER_ID = "old_user_Id";
    private static final String PROFILE_API_LAST_SYNC_TIME_STAMP = "PROFILE_API_LAST_SYNC_TIME_STAMP";
    public static final String RE_SYNC = "re_sync";
    private static final String SANITISED_PHONE_NUMBER = "sanitised_phone_number";
    private static final String SEARCH_CONTACT_LAST_TIME_STAMP = "SEARCH_CONTACT_LAST_TIME_STAMP";
    public static final ContactPrefUtils INSTANCE = new ContactPrefUtils();
    private static final CJRCommonNetworkCall.VerticalId VERTICAL_ID = CJRCommonNetworkCall.VerticalId.COMS;

    private ContactPrefUtils() {
    }

    @JvmStatic
    public static final AAnYcst getPref(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return AAnYcst.aXYSYCVY.osx7Pl0E(context, VERTICAL_ID);
    }

    public final long getLastHealthApiTimestamp$contacts_sdk_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getPref(context).rtsRj(HEALTH_API_LAST_TIME_STAMP, 0L, false);
    }

    public final long getLastLocalAddUpdateContactSyncedTime$contacts_sdk_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getPref(context).rtsRj(LAST_LOCAL_ADD_UPDATE_CONTACT_SYNCED_TIME, 0L, false);
    }

    public final long getLastLocalDeletedContactSyncedTime$contacts_sdk_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getPref(context).rtsRj(LAST_LOCAL_DELETE_CONTACT_SYNCED_TIME, 0L, false);
    }

    public final long getLastSyncForDeltaOnLaunch$contacts_sdk_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getPref(context).rtsRj(DELTA_LAUNCH_LAST_SYNC_TIME_STAMP, 0L, false);
    }

    public final long getLastSyncTimeStampForProfile$contacts_sdk_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getPref(context).rtsRj(PROFILE_API_LAST_SYNC_TIME_STAMP, 0L, false);
    }

    public final String getOldUserID(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getPref(context).bsO5Vo(OLD_USER_ID, "", false);
    }

    public final boolean getReSync(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getPref(context).qLLw0g(RE_SYNC, false, false);
    }

    public final long getSearchTimeStamp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getPref(context).rtsRj(SEARCH_CONTACT_LAST_TIME_STAMP, 0L, false);
    }

    public final boolean getSyncStatus(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getPref(context).qLLw0g(LOCAL_SYNC_STATUS, false, false);
    }

    public final void resetAllTimestamps$contacts_sdk_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        resetLastLocalAllContactSyncedTime$contacts_sdk_release(context);
    }

    public final void resetLastLocalAllContactSyncedTime$contacts_sdk_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        saveLastLocalAddUpdateContactSyncedTime$contacts_sdk_release(context, 0L);
        saveLastLocalDeleteContactSyncedTime$contacts_sdk_release(context, 0L);
    }

    public final void saveHealthApiTimestamp$contacts_sdk_release(Context context, long timestamp) {
        Intrinsics.checkNotNullParameter(context, "context");
        getPref(context).nyeBEo(HEALTH_API_LAST_TIME_STAMP, timestamp, false);
    }

    public final void saveLastLocalAddUpdateContactSyncedTime$contacts_sdk_release(Context context, long timestamp) {
        Intrinsics.checkNotNullParameter(context, "context");
        getPref(context).nyeBEo(LAST_LOCAL_ADD_UPDATE_CONTACT_SYNCED_TIME, timestamp, false);
    }

    public final void saveLastLocalDeleteContactSyncedTime$contacts_sdk_release(Context context, long timestamp) {
        Intrinsics.checkNotNullParameter(context, "context");
        getPref(context).nyeBEo(LAST_LOCAL_DELETE_CONTACT_SYNCED_TIME, timestamp, false);
    }

    public final void saveLastSyncTimestampForProfile$contacts_sdk_release(Context context, long timestamp) {
        Intrinsics.checkNotNullParameter(context, "context");
        getPref(context).nyeBEo(PROFILE_API_LAST_SYNC_TIME_STAMP, timestamp, false);
    }

    public final void setLastSyncForDeltaOnLaunch$contacts_sdk_release(Context context, long timestamp) {
        Intrinsics.checkNotNullParameter(context, "context");
        getPref(context).nyeBEo(DELTA_LAUNCH_LAST_SYNC_TIME_STAMP, timestamp, false);
    }

    public final void setOldUserID(Context context, String data) {
        Intrinsics.checkNotNullParameter(context, "context");
        getPref(context).wtGiK9b(OLD_USER_ID, data, false);
    }

    public final void setReSync(Context context, boolean data) {
        Intrinsics.checkNotNullParameter(context, "context");
        getPref(context).eImdmIyv(RE_SYNC, data, false);
    }

    public final void setSearchTimeStamp(Context context, long data) {
        Intrinsics.checkNotNullParameter(context, "context");
        getPref(context).nyeBEo(SEARCH_CONTACT_LAST_TIME_STAMP, data, false);
    }

    public final void setSyncStatus(Context context, boolean value) {
        Intrinsics.checkNotNullParameter(context, "context");
        getPref(context).eImdmIyv(LOCAL_SYNC_STATUS, value, false);
    }
}
