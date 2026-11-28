package com.paytmbank.bankmt;

import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import java.util.Map;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Qq2TyU2J {
    public PBNetworkDataModel aXYSYCVY;
    public PBCommonNetworkCall.VerticalId dUI84;
    public Map eLbhX59K;
    public String eszJ2B0a;
    public String ivfTYNl;
    public PBCommonNetworkCall.UserFacing oZ7qYn;
    public PBCommonNetworkCall.MethodType osx7Pl0E;
    public boolean qLLw0g;
    public String rjljd6i;
    public Map zDWsfFRp;
    public boolean zPJpxWz;

    public Qq2TyU2J(String str, PBNetworkDataModel pBNetworkDataModel, Map map, Map map2, String str2, PBCommonNetworkCall.MethodType methodType, PBCommonNetworkCall.VerticalId vertical, PBCommonNetworkCall.UserFacing userFacing, String screenName, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        Intrinsics.checkNotNullParameter(userFacing, "userFacing");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.eszJ2B0a = str;
        this.aXYSYCVY = pBNetworkDataModel;
        this.eLbhX59K = map;
        this.zDWsfFRp = map2;
        this.ivfTYNl = str2;
        this.osx7Pl0E = methodType;
        this.dUI84 = vertical;
        this.oZ7qYn = userFacing;
        this.rjljd6i = screenName;
        this.zPJpxWz = z10;
        this.qLLw0g = z11;
    }

    public final void aXYSYCVY(PBCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(verticalId, "<set-?>");
        this.dUI84 = verticalId;
    }

    public final void dUI84(String str) {
        this.eszJ2B0a = str;
    }

    public final void eLbhX59K(PBNetworkDataModel pBNetworkDataModel) {
        this.aXYSYCVY = pBNetworkDataModel;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Qq2TyU2J)) {
            return false;
        }
        Qq2TyU2J qq2TyU2J = (Qq2TyU2J) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, qq2TyU2J.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, qq2TyU2J.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, qq2TyU2J.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, qq2TyU2J.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, qq2TyU2J.ivfTYNl) && this.osx7Pl0E == qq2TyU2J.osx7Pl0E && this.dUI84 == qq2TyU2J.dUI84 && this.oZ7qYn == qq2TyU2J.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, qq2TyU2J.rjljd6i) && this.zPJpxWz == qq2TyU2J.zPJpxWz && this.qLLw0g == qq2TyU2J.qLLw0g;
    }

    public final void eszJ2B0a(PBCommonNetworkCall.MethodType methodType) {
        this.osx7Pl0E = methodType;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PBNetworkDataModel pBNetworkDataModel = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (pBNetworkDataModel == null ? 0 : pBNetworkDataModel.hashCode())) * 31;
        Map map = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map map2 = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str2 = this.ivfTYNl;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        PBCommonNetworkCall.MethodType methodType = this.osx7Pl0E;
        return ((((((((((iHashCode5 + (methodType != null ? methodType.hashCode() : 0)) * 31) + this.dUI84.hashCode()) * 31) + this.oZ7qYn.hashCode()) * 31) + this.rjljd6i.hashCode()) * 31) + Boolean.hashCode(this.zPJpxWz)) * 31) + Boolean.hashCode(this.qLLw0g);
    }

    public final void ivfTYNl(Map map) {
        this.zDWsfFRp = map;
    }

    public final PBCommonNetworkCall.UserFacing mTWLV() {
        return this.oZ7qYn;
    }

    public final boolean oZ7qYn() {
        return this.zPJpxWz;
    }

    public final boolean osx7Pl0E() {
        return this.qLLw0g;
    }

    public final Map q1ORKN() {
        return this.eLbhX59K;
    }

    public final PBNetworkDataModel qLLw0g() {
        return this.aXYSYCVY;
    }

    public final PBCommonNetworkCall.VerticalId rJCQt16() {
        return this.dUI84;
    }

    public final Map rjljd6i() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "WalletNetworkRequestData(url=" + this.eszJ2B0a + ", model=" + this.aXYSYCVY + ", queryParams=" + this.eLbhX59K + ", headers=" + this.zDWsfFRp + ", requestBody=" + this.ivfTYNl + ", methodType=" + this.osx7Pl0E + ", vertical=" + this.dUI84 + ", userFacing=" + this.oZ7qYn + ", screenName=" + this.rjljd6i + ", appendSimSubscriptionId=" + this.zPJpxWz + ", appendDefaultParams=" + this.qLLw0g + ")";
    }

    public final String uTIfLNK0() {
        return this.ivfTYNl;
    }

    public final String uYRSwDm() {
        return this.rjljd6i;
    }

    public final String yxejkub() {
        return this.eszJ2B0a;
    }

    public final void zDWsfFRp(String str) {
        this.ivfTYNl = str;
    }

    public final PBCommonNetworkCall.MethodType zPJpxWz() {
        return this.osx7Pl0E;
    }

    public /* synthetic */ Qq2TyU2J(String str, PBNetworkDataModel pBNetworkDataModel, Map map, Map map2, String str2, PBCommonNetworkCall.MethodType methodType, PBCommonNetworkCall.VerticalId verticalId, PBCommonNetworkCall.UserFacing userFacing, String str3, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : pBNetworkDataModel, (i10 & 4) != 0 ? null : map, (i10 & 8) != 0 ? null : map2, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? null : methodType, (i10 & 64) != 0 ? PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER : verticalId, (i10 & 128) != 0 ? PBCommonNetworkCall.UserFacing.USER_FACING : userFacing, (i10 & 256) != 0 ? FtRxP0tp.class.getSimpleName() : str3, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? true : z11);
    }
}
