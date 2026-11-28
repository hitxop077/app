package com.paytm.android.chat.data.models.channels.base;

import com.paytm.android.chat.data.models.channels.membership.CPCMembership;
import com.paytm.android.chat.data.models.sync.base.CPCSyncState;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class MPCBaseChannel {
    public CPCMembership aXYSYCVY;
    public CPCSyncState eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0085\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/paytm/android/chat/data/models/channels/base/MPCBaseChannel$ParticipantKeySource;", "", "<init>", "(Ljava/lang/String;I)V", "SENDBIRD", "IDENTIFIER", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum ParticipantKeySource {
        SENDBIRD,
        IDENTIFIER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ParticipantKeySource> getEntries() {
            return $ENTRIES;
        }
    }

    public MPCBaseChannel(CPCSyncState syncState, CPCMembership cPCMembership) {
        Intrinsics.checkNotNullParameter(syncState, "syncState");
        this.eszJ2B0a = syncState;
        this.aXYSYCVY = cPCMembership;
    }

    public final CPCSyncState aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final void eLbhX59K(CPCMembership cPCMembership) {
        this.aXYSYCVY = cPCMembership;
    }

    public final CPCMembership eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public final void zDWsfFRp(CPCSyncState cPCSyncState) {
        Intrinsics.checkNotNullParameter(cPCSyncState, "<set-?>");
        this.eszJ2B0a = cPCSyncState;
    }
}
