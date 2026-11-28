package net.one97.paytm.profilecard.entity;

import android.graphics.Bitmap;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import java.util.Objects;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LNd998w {
    public String aXYSYCVY;
    public Bitmap dUI84;
    public String eLbhX59K;
    public RFQ3AA8 eszJ2B0a;
    public String ivfTYNl;
    public boolean mTWLV;
    public int oZ7qYn;
    public String osx7Pl0E;
    public String q1ORKN;
    public String qLLw0g;
    public String rjljd6i;
    public String uTIfLNK0;
    public View uYRSwDm;
    public List yxejkub;
    public String zDWsfFRp;
    public boolean zPJpxWz;

    public LNd998w(RFQ3AA8 profileCase, String name, String str, String upiNumber, String defaultBank, String maskedAccountNumber, Bitmap bitmap, int i10, String verticalName, boolean z10, String mSeourl, String screenName) {
        Intrinsics.checkNotNullParameter(profileCase, "profileCase");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(upiNumber, "upiNumber");
        Intrinsics.checkNotNullParameter(defaultBank, "defaultBank");
        Intrinsics.checkNotNullParameter(maskedAccountNumber, "maskedAccountNumber");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(mSeourl, "mSeourl");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.eszJ2B0a = profileCase;
        this.aXYSYCVY = name;
        this.eLbhX59K = str;
        this.zDWsfFRp = upiNumber;
        this.ivfTYNl = defaultBank;
        this.osx7Pl0E = maskedAccountNumber;
        this.dUI84 = bitmap;
        this.oZ7qYn = i10;
        this.rjljd6i = verticalName;
        this.zPJpxWz = z10;
        this.qLLw0g = mSeourl;
        this.q1ORKN = screenName;
        this.uTIfLNK0 = "";
    }

    public final String aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final void bsO5Vo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.aXYSYCVY = str;
    }

    public final void c1pvtY(RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<set-?>");
        this.eszJ2B0a = rfq3aa8;
    }

    public final int dUI84() {
        return this.oZ7qYn;
    }

    public final void eImdmIyv(boolean z10) {
        this.zPJpxWz = z10;
    }

    public final boolean eLbhX59K() {
        return this.mTWLV;
    }

    public final void eTQUrp(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.q1ORKN = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return this.eszJ2B0a == lNd998w.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lNd998w.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, lNd998w.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, lNd998w.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, lNd998w.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, lNd998w.dUI84) && this.oZ7qYn == lNd998w.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, lNd998w.rjljd6i) && this.zPJpxWz == lNd998w.zPJpxWz && Intrinsics.areEqual(this.qLLw0g, lNd998w.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, lNd998w.q1ORKN);
    }

    public final String eszJ2B0a() {
        return this.uTIfLNK0;
    }

    public final void fk0tr(View view) {
        this.uYRSwDm = view;
    }

    public final void gA0EO(List list) {
        this.yxejkub = list;
    }

    public int hashCode() {
        RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
        String str = this.aXYSYCVY;
        String str2 = this.eLbhX59K;
        String str3 = this.zDWsfFRp;
        String str4 = this.ivfTYNl;
        String str5 = this.osx7Pl0E;
        Bitmap bitmap = this.dUI84;
        Integer numValueOf = Integer.valueOf(this.oZ7qYn);
        Boolean boolValueOf = Boolean.valueOf(this.zPJpxWz);
        String str6 = this.qLLw0g;
        List list = this.yxejkub;
        View view = this.uYRSwDm;
        return Objects.hash(rfq3aa8, str, str2, str3, str4, str5, bitmap, numValueOf, boolValueOf, str6, list, view != null ? view.getImageUrl() : null, this.uTIfLNK0);
    }

    public final String ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final void jAM6dcNA(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ivfTYNl = str;
    }

    public final void jdF33N(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rjljd6i = str;
    }

    public final void mK94T(Bitmap bitmap) {
        this.dUI84 = bitmap;
    }

    public final boolean mTWLV() {
        return this.zPJpxWz;
    }

    public final void n84TFkA9(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.osx7Pl0E = str;
    }

    public final void nyeBEo(String str) {
        this.eLbhX59K = str;
    }

    public final RFQ3AA8 oZ7qYn() {
        return this.eszJ2B0a;
    }

    public final String osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public final void oyaOvpOs(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.qLLw0g = str;
    }

    public final String q1ORKN() {
        return this.zDWsfFRp;
    }

    public final String qLLw0g() {
        return this.eLbhX59K;
    }

    public final void rJCQt16(String str) {
        if (str != null) {
            this.uTIfLNK0 = str;
        }
    }

    public final Bitmap rjljd6i() {
        return this.dUI84;
    }

    public final void rtsRj(boolean z10) {
        this.mTWLV = z10;
    }

    public final void sMxPLer(int i10) {
        this.oZ7qYn = i10;
    }

    public String toString() {
        return "ProfileData(profileCase=" + this.eszJ2B0a + ", name=" + this.aXYSYCVY + ", upiID=" + this.eLbhX59K + ", upiNumber=" + this.zDWsfFRp + ", defaultBank=" + this.ivfTYNl + ", maskedAccountNumber=" + this.osx7Pl0E + ", qrBitmap=" + this.dUI84 + ", nameType=" + this.oZ7qYn + ", verticalName=" + this.rjljd6i + ", isProfileImageChange=" + this.zPJpxWz + ", mSeourl=" + this.qLLw0g + ", screenName=" + this.q1ORKN + ")";
    }

    public final String uTIfLNK0() {
        return this.rjljd6i;
    }

    public final List uYRSwDm() {
        return this.yxejkub;
    }

    public final void wtGiK9b(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.zDWsfFRp = str;
    }

    public final View yxejkub() {
        return this.uYRSwDm;
    }

    public final String zDWsfFRp() {
        return this.qLLw0g;
    }

    public final String zPJpxWz() {
        return this.q1ORKN;
    }

    public /* synthetic */ LNd998w(RFQ3AA8 rfq3aa8, String str, String str2, String str3, String str4, String str5, Bitmap bitmap, int i10, String str6, boolean z10, String str7, String str8, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? RFQ3AA8.SHIMMER : rfq3aa8, (i11 & 2) != 0 ? "" : str, (i11 & 4) != 0 ? "" : str2, (i11 & 8) != 0 ? "" : str3, (i11 & 16) != 0 ? "" : str4, (i11 & 32) != 0 ? "" : str5, (i11 & 64) != 0 ? null : bitmap, (i11 & 128) != 0 ? yc.AAnYcst.W7Cnq5.DEFAULT.getValue() : i10, (i11 & 256) != 0 ? "" : str6, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z10, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? "" : str7, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? "" : str8);
    }
}
