package net.one97.paytm.design.element;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\f\u0010\u0010J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0018J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010%R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010%R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\"\u001a\u0004\b*\u0010\u001a\"\u0004\b+\u0010%R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\"\u001a\u0004\b-\u0010\u001a\"\u0004\b.\u0010%R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\"\u001a\u0004\b0\u0010\u001a\"\u0004\b1\u0010%R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\"\u001a\u0004\b3\u0010\u001a\"\u0004\b4\u0010%R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010\"\u001a\u0004\b6\u0010\u001a\"\u0004\b7\u0010%R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010\u0018\"\u0004\b;\u0010<¨\u0006="}, d2 = {"Lnet/one97/paytm/design/element/PaytmVoiceSearchConfiguration;", "Landroid/os/Parcelable;", "", "suggestionLocalizedText", "useKeyboardLocalizedText", "useKeyboardInsteadLocalizedText", "listeningLocalizedText", "errorLocalizedText", "tryAgainLocalizedText", "trySayingLocalizedText", "", "speechInputCompleteSilenceLength", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "Landroid/content/Context;", "context", "(Landroid/content/Context;)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "zDWsfFRp", "q1ORKN", "(Ljava/lang/String;)V", "vo5p9AUA", "oZ7qYn", "mTWLV", "gmzPK", "dUI84", "yxejkub", "zYD7SXW6", "aXYSYCVY", "zPJpxWz", "xINpNt2d", "eszJ2B0a", "rjljd6i", "fdmP9GD", "ivfTYNl", "uTIfLNK0", "vskcqLTQ", "osx7Pl0E", "uYRSwDm", "pz7TsV", "I", "eLbhX59K", "qLLw0g", "(I)V", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaytmVoiceSearchConfiguration implements Parcelable {
    public static final Parcelable.Creator<PaytmVoiceSearchConfiguration> CREATOR = new MY3jR();
    public static final int dNE3s = 8;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public String tryAgainLocalizedText;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public String useKeyboardInsteadLocalizedText;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public String suggestionLocalizedText;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata and from toString */
    public int speechInputCompleteSilenceLength;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public String useKeyboardLocalizedText;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata and from toString */
    public String trySayingLocalizedText;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public String errorLocalizedText;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public String listeningLocalizedText;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final PaytmVoiceSearchConfiguration[] newArray(int i10) {
            return new PaytmVoiceSearchConfiguration[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final PaytmVoiceSearchConfiguration createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PaytmVoiceSearchConfiguration(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt());
        }
    }

    public PaytmVoiceSearchConfiguration(String suggestionLocalizedText, String useKeyboardLocalizedText, String useKeyboardInsteadLocalizedText, String listeningLocalizedText, String errorLocalizedText, String tryAgainLocalizedText, String trySayingLocalizedText, int i10) {
        Intrinsics.checkNotNullParameter(suggestionLocalizedText, "suggestionLocalizedText");
        Intrinsics.checkNotNullParameter(useKeyboardLocalizedText, "useKeyboardLocalizedText");
        Intrinsics.checkNotNullParameter(useKeyboardInsteadLocalizedText, "useKeyboardInsteadLocalizedText");
        Intrinsics.checkNotNullParameter(listeningLocalizedText, "listeningLocalizedText");
        Intrinsics.checkNotNullParameter(errorLocalizedText, "errorLocalizedText");
        Intrinsics.checkNotNullParameter(tryAgainLocalizedText, "tryAgainLocalizedText");
        Intrinsics.checkNotNullParameter(trySayingLocalizedText, "trySayingLocalizedText");
        this.suggestionLocalizedText = suggestionLocalizedText;
        this.useKeyboardLocalizedText = useKeyboardLocalizedText;
        this.useKeyboardInsteadLocalizedText = useKeyboardInsteadLocalizedText;
        this.listeningLocalizedText = listeningLocalizedText;
        this.errorLocalizedText = errorLocalizedText;
        this.tryAgainLocalizedText = tryAgainLocalizedText;
        this.trySayingLocalizedText = trySayingLocalizedText;
        this.speechInputCompleteSilenceLength = i10;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getListeningLocalizedText() {
        return this.listeningLocalizedText;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final String getUseKeyboardInsteadLocalizedText() {
        return this.useKeyboardInsteadLocalizedText;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final int getSpeechInputCompleteSilenceLength() {
        return this.speechInputCompleteSilenceLength;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaytmVoiceSearchConfiguration)) {
            return false;
        }
        PaytmVoiceSearchConfiguration paytmVoiceSearchConfiguration = (PaytmVoiceSearchConfiguration) other;
        return Intrinsics.areEqual(this.suggestionLocalizedText, paytmVoiceSearchConfiguration.suggestionLocalizedText) && Intrinsics.areEqual(this.useKeyboardLocalizedText, paytmVoiceSearchConfiguration.useKeyboardLocalizedText) && Intrinsics.areEqual(this.useKeyboardInsteadLocalizedText, paytmVoiceSearchConfiguration.useKeyboardInsteadLocalizedText) && Intrinsics.areEqual(this.listeningLocalizedText, paytmVoiceSearchConfiguration.listeningLocalizedText) && Intrinsics.areEqual(this.errorLocalizedText, paytmVoiceSearchConfiguration.errorLocalizedText) && Intrinsics.areEqual(this.tryAgainLocalizedText, paytmVoiceSearchConfiguration.tryAgainLocalizedText) && Intrinsics.areEqual(this.trySayingLocalizedText, paytmVoiceSearchConfiguration.trySayingLocalizedText) && this.speechInputCompleteSilenceLength == paytmVoiceSearchConfiguration.speechInputCompleteSilenceLength;
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getErrorLocalizedText() {
        return this.errorLocalizedText;
    }

    public int hashCode() {
        return (((((((((((((this.suggestionLocalizedText.hashCode() * 31) + this.useKeyboardLocalizedText.hashCode()) * 31) + this.useKeyboardInsteadLocalizedText.hashCode()) * 31) + this.listeningLocalizedText.hashCode()) * 31) + this.errorLocalizedText.hashCode()) * 31) + this.tryAgainLocalizedText.hashCode()) * 31) + this.trySayingLocalizedText.hashCode()) * 31) + Integer.hashCode(this.speechInputCompleteSilenceLength);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getTryAgainLocalizedText() {
        return this.tryAgainLocalizedText;
    }

    public final void mTWLV(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.useKeyboardLocalizedText = str;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final String getUseKeyboardLocalizedText() {
        return this.useKeyboardLocalizedText;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getTrySayingLocalizedText() {
        return this.trySayingLocalizedText;
    }

    public final void q1ORKN(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.suggestionLocalizedText = str;
    }

    public final void qLLw0g(int i10) {
        this.speechInputCompleteSilenceLength = i10;
    }

    public final void rjljd6i(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorLocalizedText = str;
    }

    public String toString() {
        return "PaytmVoiceSearchConfiguration(suggestionLocalizedText=" + this.suggestionLocalizedText + ", useKeyboardLocalizedText=" + this.useKeyboardLocalizedText + ", useKeyboardInsteadLocalizedText=" + this.useKeyboardInsteadLocalizedText + ", listeningLocalizedText=" + this.listeningLocalizedText + ", errorLocalizedText=" + this.errorLocalizedText + ", tryAgainLocalizedText=" + this.tryAgainLocalizedText + ", trySayingLocalizedText=" + this.trySayingLocalizedText + ", speechInputCompleteSilenceLength=" + this.speechInputCompleteSilenceLength + ")";
    }

    public final void uTIfLNK0(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tryAgainLocalizedText = str;
    }

    public final void uYRSwDm(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.trySayingLocalizedText = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.suggestionLocalizedText);
        dest.writeString(this.useKeyboardLocalizedText);
        dest.writeString(this.useKeyboardInsteadLocalizedText);
        dest.writeString(this.listeningLocalizedText);
        dest.writeString(this.errorLocalizedText);
        dest.writeString(this.tryAgainLocalizedText);
        dest.writeString(this.trySayingLocalizedText);
        dest.writeInt(this.speechInputCompleteSilenceLength);
    }

    public final void yxejkub(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.useKeyboardInsteadLocalizedText = str;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getSuggestionLocalizedText() {
        return this.suggestionLocalizedText;
    }

    public final void zPJpxWz(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.listeningLocalizedText = str;
    }

    public /* synthetic */ PaytmVoiceSearchConfiguration(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "Check And Balance" : str, (i11 & 2) != 0 ? "Use Keyboard" : str2, (i11 & 4) != 0 ? "Use Keyboard Instead" : str3, (i11 & 8) != 0 ? "Listening..." : str4, (i11 & 16) != 0 ? "Didn't get that. Try Speaking again." : str5, (i11 & 32) != 0 ? "Try Again" : str6, (i11 & 64) != 0 ? "Try saying" : str7, (i11 & 128) != 0 ? 3000 : i10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PaytmVoiceSearchConfiguration(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Kc.JQAVH.suggestion_localized_text);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(Kc.JQAVH.use_keyboard_localized_text);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = context.getString(Kc.JQAVH.use_keyboard_instead_localized_text);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = context.getString(Kc.JQAVH.listening_localized_text);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String string5 = context.getString(Kc.JQAVH.error_localized_text);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        String string6 = context.getString(Kc.JQAVH.try_again_localized_text);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        String string7 = context.getString(Kc.JQAVH.try_saying_localized_text);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        this(string, string2, string3, string4, string5, string6, string7, 0, 128, null);
    }
}
