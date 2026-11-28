package com.paytm.android.chat.utils.pagingsource;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements MY3jR {
        public final p613u2.MY3jR eszJ2B0a;

        public AAnYcst(p613u2.MY3jR dbChannelEntry) {
            Intrinsics.checkNotNullParameter(dbChannelEntry, "dbChannelEntry");
            this.eszJ2B0a = dbChannelEntry;
        }

        public final p613u2.MY3jR eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.utils.pagingsource.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1046MY3jR implements MY3jR {
        public final List aXYSYCVY;
        public final int eszJ2B0a;

        public C1046MY3jR(int i10, List views) {
            Intrinsics.checkNotNullParameter(views, "views");
            this.eszJ2B0a = i10;
            this.aXYSYCVY = views;
        }

        public final List eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }
}
