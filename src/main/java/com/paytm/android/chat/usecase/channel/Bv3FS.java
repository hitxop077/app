package com.paytm.android.chat.usecase.channel;

import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class Bv3FS {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Bv3FS {
        public final List aXYSYCVY;
        public final String eLbhX59K;
        public final List eszJ2B0a;

        public final String aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final List eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K);
        }

        public final List eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "PinUnPinChannelSuccess(updateList=" + this.eszJ2B0a + ", channelAndPositionList=" + this.aXYSYCVY + ", source=" + this.eLbhX59K + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(List updateList, List list, String source) {
            super(null);
            Intrinsics.checkNotNullParameter(updateList, "updateList");
            Intrinsics.checkNotNullParameter(list, YXAkFhvmrjl.hvRdmVGIB);
            Intrinsics.checkNotNullParameter(source, "source");
            this.eszJ2B0a = updateList;
            this.aXYSYCVY = list;
            this.eLbhX59K = source;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Bv3FS {
        public static final MY3jR eszJ2B0a = new MY3jR();

        public MY3jR() {
            super(null);
        }
    }

    public /* synthetic */ Bv3FS(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public Bv3FS() {
    }
}
