package p278j2;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0007\u0018\u00002\u00020\u0001Bm\u0012\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rR6\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R$\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R$\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R$\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017¨\u0006\""}, d2 = {"Lj2/AAnYcst;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "types", "message0", "messageKey0", "message1", "messageKey1", "message2", "messageKey2", "<init>", "(Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/util/ArrayList;", "getTypes", "()Ljava/util/ArrayList;", "setTypes", "(Ljava/util/ArrayList;)V", "Ljava/lang/String;", "getMessage0", "()Ljava/lang/String;", "setMessage0", "(Ljava/lang/String;)V", "getMessageKey0", "setMessageKey0", "getMessage1", "setMessage1", "getMessageKey1", "setMessageKey1", "getMessage2", "setMessage2", "getMessageKey2", "setMessageKey2", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AAnYcst implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("message_0")
    private String message0;

    @SerializedName("message_1")
    private String message1;

    @SerializedName("message_2")
    private String message2;

    @SerializedName("message_key_0")
    private String messageKey0;

    @SerializedName("message_key_1")
    private String messageKey1;

    @SerializedName("message_key_2")
    private String messageKey2;

    @SerializedName("types")
    private ArrayList<String> types;

    public AAnYcst() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public final String getMessage0() {
        return this.message0;
    }

    public final String getMessage1() {
        return this.message1;
    }

    public final String getMessage2() {
        return this.message2;
    }

    public final String getMessageKey0() {
        return this.messageKey0;
    }

    public final String getMessageKey1() {
        return this.messageKey1;
    }

    public final String getMessageKey2() {
        return this.messageKey2;
    }

    public final ArrayList<String> getTypes() {
        return this.types;
    }

    public final void setMessage0(String str) {
        this.message0 = str;
    }

    public final void setMessage1(String str) {
        this.message1 = str;
    }

    public final void setMessage2(String str) {
        this.message2 = str;
    }

    public final void setMessageKey0(String str) {
        this.messageKey0 = str;
    }

    public final void setMessageKey1(String str) {
        this.messageKey1 = str;
    }

    public final void setMessageKey2(String str) {
        this.messageKey2 = str;
    }

    public final void setTypes(ArrayList<String> arrayList) {
        this.types = arrayList;
    }

    public AAnYcst(ArrayList<String> arrayList, String str, String str2, String str3, String str4, String str5, String str6) {
        this.types = arrayList;
        this.message0 = str;
        this.messageKey0 = str2;
        this.message1 = str3;
        this.messageKey1 = str4;
        this.message2 = str5;
        this.messageKey2 = str6;
    }

    public /* synthetic */ AAnYcst(ArrayList arrayList, String str, String str2, String str3, String str4, String str5, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : arrayList, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6);
    }
}
