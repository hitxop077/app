package net.one97.paytm.moneytransfer.eas.model.bottomsheet;

import Bf.MY3jR;
import Bf.N1vNRFSd;
import Bf.RFQ3AA8;
import Bf.XbU7b;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b0\b\u0087\b\u0018\u0000 W2\u00020\u0001:\u0001XBË\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f\u0012\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\f\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0012\u001a\u00020\n\u0012\b\b\u0002\u0010\u0013\u001a\u00020\n\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\"\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u001f¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b(\u0010%J\u001a\u0010+\u001a\u00020\n2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010'R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u0010.\u001a\u0004\b1\u0010'R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b2\u0010.\u001a\u0004\b3\u0010'R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b4\u0010.\u001a\u0004\b5\u0010'R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u0010.\u001a\u0004\b7\u0010'R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b8\u0010.\u001a\u0004\b9\u0010'R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b:\u0010.\u001a\u0004\b;\u0010'R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b\u000b\u0010>R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\f8\u0006¢\u0006\f\n\u0004\bC\u0010@\u001a\u0004\bD\u0010BR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0006¢\u0006\f\n\u0004\bE\u0010@\u001a\u0004\bF\u0010BR\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\f8\u0006¢\u0006\f\n\u0004\bG\u0010@\u001a\u0004\bH\u0010BR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bI\u0010.\u001a\u0004\bJ\u0010'R\u0017\u0010\u0012\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bK\u0010=\u001a\u0004\bL\u0010>R\u0017\u0010\u0013\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bM\u0010=\u001a\u0004\bN\u0010>R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bO\u0010.\u001a\u0004\bP\u0010'R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bQ\u0010.\u001a\u0004\bR\u0010'R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V¨\u0006Y"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/PaytmProtectUiModel;", "Landroid/os/Parcelable;", "", "typeName", "warningTitle", "warningResource", "background", "title", SFMiYa.UTILITY_KEY_DESCRIPTION, "checkBoxTitle", "", "isDefaultCheckBoxState", "", "buttonTextList", "buttonActionList", "buttonStyleList", "buttonDeeplinkList", "lottieAnimationUrl", "showTimer", "showCloseButton", "packageName", "accessibilityAppDisplayName", "", "accessibilityAppIconPngBytes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;[B)V", "LBf/XbU7b;", "eszJ2B0a", "()LBf/XbU7b;", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "getTypeName", "vo5p9AUA", "getWarningTitle", "gmzPK", "getWarningResource", "zYD7SXW6", "getBackground", "xINpNt2d", "getTitle", "fdmP9GD", "getDescription", "vskcqLTQ", "getCheckBoxTitle", "pz7TsV", "Z", "()Z", "dNE3s", "Ljava/util/List;", "getButtonTextList", "()Ljava/util/List;", "i2VlO", "getButtonActionList", "zigsCJW", "getButtonStyleList", "ca3iT", "getButtonDeeplinkList", "bBHqyf", "getLottieAnimationUrl", "xnFvJEz", "getShowTimer", "cOkM2", "getShowCloseButton", "sRtu3PUY", "getPackageName", "ytgMq", "getAccessibilityAppDisplayName", "lw3QOa", "[B", "getAccessibilityAppIconPngBytes", "()[B", "qLTwSRg", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaytmProtectUiModel implements Parcelable {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata and from toString */
    public final String lottieAnimationUrl;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata and from toString */
    public final boolean showCloseButton;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata and from toString */
    public final List buttonDeeplinkList;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata and from toString */
    public final List buttonTextList;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public final String description;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public final String warningResource;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata and from toString */
    public final List buttonActionList;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata and from toString */
    public final byte[] accessibilityAppIconPngBytes;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public final String typeName;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata and from toString */
    public final boolean isDefaultCheckBoxState;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata and from toString */
    public final String packageName;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public final String warningTitle;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata and from toString */
    public final String checkBoxTitle;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public final String title;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata and from toString */
    public final boolean showTimer;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata and from toString */
    public final String accessibilityAppDisplayName;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public final String background;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata and from toString */
    public final List buttonStyleList;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<PaytmProtectUiModel> CREATOR = new AAnYcst();
    public static final int kEFka3 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final PaytmProtectUiModel[] newArray(int i10) {
            return new PaytmProtectUiModel[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final PaytmProtectUiModel createFromParcel(Parcel parcel) {
            boolean z10;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            boolean z11 = false;
            if (parcel.readInt() != 0) {
                z11 = true;
                z10 = true;
            } else {
                z10 = true;
            }
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            boolean z12 = z10;
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList3 = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList4 = parcel.createStringArrayList();
            boolean z13 = z12;
            String string8 = parcel.readString();
            if (parcel.readInt() == 0) {
                z13 = z11;
            }
            if (parcel.readInt() == 0) {
                z13 = false;
            }
            return new PaytmProtectUiModel(string, string2, string3, string4, string5, string6, string7, z11, arrayListCreateStringArrayList, arrayListCreateStringArrayList2, arrayListCreateStringArrayList3, arrayListCreateStringArrayList4, string8, z13, z13, parcel.readString(), parcel.readString(), parcel.createByteArray());
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas.model.bottomsheet.PaytmProtectUiModel$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PaytmProtectUiModel eszJ2B0a(XbU7b model) {
            Intrinsics.checkNotNullParameter(model, "model");
            String strName = model.uYRSwDm().name();
            String strOZ7qYn = model.oZ7qYn();
            String strYxejkub = model.yxejkub();
            String strZDWsfFRp = model.zDWsfFRp();
            String strUTIfLNK0 = model.uTIfLNK0();
            String strDUI84 = model.dUI84();
            if (strDUI84 == null) {
                strDUI84 = "";
            }
            String str = strDUI84;
            String strOsx7Pl0E = model.osx7Pl0E();
            boolean zMTWLV = model.mTWLV();
            List listIvfTYNl = model.ivfTYNl();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listIvfTYNl, 10));
            Iterator it2 = listIvfTYNl.iterator();
            while (it2.hasNext()) {
                arrayList.add(((RFQ3AA8) it2.next()).zDWsfFRp());
            }
            List listIvfTYNl2 = model.ivfTYNl();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listIvfTYNl2, 10));
            Iterator it3 = listIvfTYNl2.iterator();
            while (it3.hasNext()) {
                arrayList2.add(((RFQ3AA8) it3.next()).eszJ2B0a());
            }
            List listIvfTYNl3 = model.ivfTYNl();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listIvfTYNl3, 10));
            Iterator it4 = listIvfTYNl3.iterator();
            while (it4.hasNext()) {
                arrayList3.add(((RFQ3AA8) it4.next()).eLbhX59K());
            }
            List listIvfTYNl4 = model.ivfTYNl();
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listIvfTYNl4, 10));
            Iterator it5 = listIvfTYNl4.iterator();
            while (it5.hasNext()) {
                arrayList4.add(((RFQ3AA8) it5.next()).aXYSYCVY());
            }
            String strRjljd6i = model.rjljd6i();
            boolean zQ1ORKN = model.q1ORKN();
            boolean zQLLw0g = model.qLLw0g();
            String strZPJpxWz = model.zPJpxWz();
            String strAXYSYCVY = model.aXYSYCVY();
            MY3jR mY3jRELbhX59K = model.eLbhX59K();
            return new PaytmProtectUiModel(strName, strOZ7qYn, strYxejkub, strZDWsfFRp, strUTIfLNK0, str, strOsx7Pl0E, zMTWLV, arrayList, arrayList2, arrayList3, arrayList4, strRjljd6i, zQ1ORKN, zQLLw0g, strZPJpxWz, strAXYSYCVY, mY3jRELbhX59K != null ? mY3jRELbhX59K.eszJ2B0a() : null);
        }

        public Companion() {
        }
    }

    public PaytmProtectUiModel(String typeName, String str, String str2, String str3, String title, String description, String str4, boolean z10, List buttonTextList, List buttonActionList, List buttonStyleList, List buttonDeeplinkList, String str5, boolean z11, boolean z12, String str6, String str7, byte[] bArr) {
        Intrinsics.checkNotNullParameter(typeName, "typeName");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(buttonTextList, "buttonTextList");
        Intrinsics.checkNotNullParameter(buttonActionList, "buttonActionList");
        Intrinsics.checkNotNullParameter(buttonStyleList, "buttonStyleList");
        Intrinsics.checkNotNullParameter(buttonDeeplinkList, "buttonDeeplinkList");
        this.typeName = typeName;
        this.warningTitle = str;
        this.warningResource = str2;
        this.background = str3;
        this.title = title;
        this.description = description;
        this.checkBoxTitle = str4;
        this.isDefaultCheckBoxState = z10;
        this.buttonTextList = buttonTextList;
        this.buttonActionList = buttonActionList;
        this.buttonStyleList = buttonStyleList;
        this.buttonDeeplinkList = buttonDeeplinkList;
        this.lottieAnimationUrl = str5;
        this.showTimer = z11;
        this.showCloseButton = z12;
        this.packageName = str6;
        this.accessibilityAppDisplayName = str7;
        this.accessibilityAppIconPngBytes = bArr;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaytmProtectUiModel)) {
            return false;
        }
        PaytmProtectUiModel paytmProtectUiModel = (PaytmProtectUiModel) other;
        return Intrinsics.areEqual(this.typeName, paytmProtectUiModel.typeName) && Intrinsics.areEqual(this.warningTitle, paytmProtectUiModel.warningTitle) && Intrinsics.areEqual(this.warningResource, paytmProtectUiModel.warningResource) && Intrinsics.areEqual(this.background, paytmProtectUiModel.background) && Intrinsics.areEqual(this.title, paytmProtectUiModel.title) && Intrinsics.areEqual(this.description, paytmProtectUiModel.description) && Intrinsics.areEqual(this.checkBoxTitle, paytmProtectUiModel.checkBoxTitle) && this.isDefaultCheckBoxState == paytmProtectUiModel.isDefaultCheckBoxState && Intrinsics.areEqual(this.buttonTextList, paytmProtectUiModel.buttonTextList) && Intrinsics.areEqual(this.buttonActionList, paytmProtectUiModel.buttonActionList) && Intrinsics.areEqual(this.buttonStyleList, paytmProtectUiModel.buttonStyleList) && Intrinsics.areEqual(this.buttonDeeplinkList, paytmProtectUiModel.buttonDeeplinkList) && Intrinsics.areEqual(this.lottieAnimationUrl, paytmProtectUiModel.lottieAnimationUrl) && this.showTimer == paytmProtectUiModel.showTimer && this.showCloseButton == paytmProtectUiModel.showCloseButton && Intrinsics.areEqual(this.packageName, paytmProtectUiModel.packageName) && Intrinsics.areEqual(this.accessibilityAppDisplayName, paytmProtectUiModel.accessibilityAppDisplayName) && Intrinsics.areEqual(this.accessibilityAppIconPngBytes, paytmProtectUiModel.accessibilityAppIconPngBytes);
    }

    public final XbU7b eszJ2B0a() {
        N1vNRFSd n1vNRFSdValueOf;
        List list = this.buttonTextList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            String str2 = (String) CollectionsKt.getOrNull(this.buttonStyleList, i10);
            if (str2 == null) {
                str2 = "template_blue";
            }
            arrayList.add(new RFQ3AA8(str, str2, (String) CollectionsKt.getOrNull(this.buttonActionList, i10), (String) CollectionsKt.getOrNull(this.buttonDeeplinkList, i10)));
            i10 = i11;
        }
        try {
            n1vNRFSdValueOf = N1vNRFSd.valueOf(this.typeName);
        } catch (Exception unused) {
            n1vNRFSdValueOf = N1vNRFSd.ACTIVE_CALL;
        }
        return new XbU7b(n1vNRFSdValueOf, this.warningTitle, this.warningResource, this.background, this.title, this.description, this.checkBoxTitle, this.isDefaultCheckBoxState, arrayList, this.lottieAnimationUrl, this.showTimer, this.showCloseButton, this.packageName, this.accessibilityAppDisplayName, this.accessibilityAppIconPngBytes != null ? new MY3jR(this.accessibilityAppIconPngBytes) : null);
    }

    public int hashCode() {
        int iHashCode = this.typeName.hashCode() * 31;
        String str = this.warningTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.warningResource;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.background;
        int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31;
        String str4 = this.checkBoxTitle;
        int iHashCode5 = (((((((((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.isDefaultCheckBoxState)) * 31) + this.buttonTextList.hashCode()) * 31) + this.buttonActionList.hashCode()) * 31) + this.buttonStyleList.hashCode()) * 31) + this.buttonDeeplinkList.hashCode()) * 31;
        String str5 = this.lottieAnimationUrl;
        int iHashCode6 = (((((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + Boolean.hashCode(this.showTimer)) * 31) + Boolean.hashCode(this.showCloseButton)) * 31;
        String str6 = this.packageName;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.accessibilityAppDisplayName;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        byte[] bArr = this.accessibilityAppIconPngBytes;
        return iHashCode8 + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public String toString() {
        return "PaytmProtectUiModel(typeName=" + this.typeName + ", warningTitle=" + this.warningTitle + ", warningResource=" + this.warningResource + ", background=" + this.background + ", title=" + this.title + ", description=" + this.description + ", checkBoxTitle=" + this.checkBoxTitle + ", isDefaultCheckBoxState=" + this.isDefaultCheckBoxState + ", buttonTextList=" + this.buttonTextList + ", buttonActionList=" + this.buttonActionList + ", buttonStyleList=" + this.buttonStyleList + ", buttonDeeplinkList=" + this.buttonDeeplinkList + ", lottieAnimationUrl=" + this.lottieAnimationUrl + ", showTimer=" + this.showTimer + ", showCloseButton=" + this.showCloseButton + ", packageName=" + this.packageName + ", accessibilityAppDisplayName=" + this.accessibilityAppDisplayName + ", accessibilityAppIconPngBytes=" + Arrays.toString(this.accessibilityAppIconPngBytes) + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.typeName);
        dest.writeString(this.warningTitle);
        dest.writeString(this.warningResource);
        dest.writeString(this.background);
        dest.writeString(this.title);
        dest.writeString(this.description);
        dest.writeString(this.checkBoxTitle);
        dest.writeInt(this.isDefaultCheckBoxState ? 1 : 0);
        dest.writeStringList(this.buttonTextList);
        dest.writeStringList(this.buttonActionList);
        dest.writeStringList(this.buttonStyleList);
        dest.writeStringList(this.buttonDeeplinkList);
        dest.writeString(this.lottieAnimationUrl);
        dest.writeInt(this.showTimer ? 1 : 0);
        dest.writeInt(this.showCloseButton ? 1 : 0);
        dest.writeString(this.packageName);
        dest.writeString(this.accessibilityAppDisplayName);
        dest.writeByteArray(this.accessibilityAppIconPngBytes);
    }
}
