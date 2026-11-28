package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007J\u001e\u0010\t\u001a\u00020\n2\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007R&\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/common/entity/vipcashback/Data;", "", "<init>", "()V", "gratificationDataModel", "Ljava/util/ArrayList;", "Lnet/one97/paytm/common/entity/vipcashback/GratificationDataModel;", "Lkotlin/collections/ArrayList;", "getGratificationDataModel", "setGratificationDataModel", "", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Data {
    public static final int $stable = 8;

    @SerializedName("gratifications")
    private ArrayList<GratificationDataModel> gratificationDataModel;

    public final ArrayList<GratificationDataModel> getGratificationDataModel() {
        return this.gratificationDataModel;
    }

    public final void setGratificationDataModel(ArrayList<GratificationDataModel> gratificationDataModel) {
        Intrinsics.checkNotNullParameter(gratificationDataModel, "gratificationDataModel");
        this.gratificationDataModel = gratificationDataModel;
    }
}
