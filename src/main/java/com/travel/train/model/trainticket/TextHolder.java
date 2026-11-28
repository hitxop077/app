package com.travel.train.model.trainticket;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001R2\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/travel/train/model/trainticket/TextHolder;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "text", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "colour", "<init>", "(Ljava/util/ArrayList;Ljava/lang/String;)V", "getText", "()Ljava/util/ArrayList;", "setText", "(Ljava/util/ArrayList;)V", "getColour", "()Ljava/lang/String;", "setColour", "(Ljava/lang/String;)V", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TextHolder extends IJRPaytmDataModel {

    @SerializedName("colour")
    private String colour;

    @SerializedName("text")
    private ArrayList<String> text;

    public TextHolder() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TextHolder copy$default(TextHolder textHolder, ArrayList arrayList, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            arrayList = textHolder.text;
        }
        if ((i10 & 2) != 0) {
            str = textHolder.colour;
        }
        return textHolder.copy(arrayList, str);
    }

    public final ArrayList<String> component1() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getColour() {
        return this.colour;
    }

    public final TextHolder copy(ArrayList<String> text, String colour) {
        return new TextHolder(text, colour);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextHolder)) {
            return false;
        }
        TextHolder textHolder = (TextHolder) other;
        return Intrinsics.areEqual(this.text, textHolder.text) && Intrinsics.areEqual(this.colour, textHolder.colour);
    }

    public final String getColour() {
        return this.colour;
    }

    public final ArrayList<String> getText() {
        return this.text;
    }

    public int hashCode() {
        ArrayList<String> arrayList = this.text;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        String str = this.colour;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final void setColour(String str) {
        this.colour = str;
    }

    public final void setText(ArrayList<String> arrayList) {
        this.text = arrayList;
    }

    public String toString() {
        return "TextHolder(text=" + this.text + ", colour=" + this.colour + ")";
    }

    public /* synthetic */ TextHolder(ArrayList arrayList, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : arrayList, (i10 & 2) != 0 ? null : str);
    }

    public TextHolder(ArrayList<String> arrayList, String str) {
        this.text = arrayList;
        this.colour = str;
    }
}
