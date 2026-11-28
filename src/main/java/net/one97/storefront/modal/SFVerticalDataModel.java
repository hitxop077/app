package net.one97.storefront.modal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lnet/one97/storefront/modal/SFVerticalDataModel;", "", "verticalData", "dataType", "", "destinationItemList", "verticalProperties", "Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "originalView", "Lnet/one97/storefront/modal/sfcommon/View;", "<init>", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;Lnet/one97/storefront/modal/sfcommon/SFJsonObject;Lnet/one97/storefront/modal/sfcommon/View;)V", "getVerticalData", "()Ljava/lang/Object;", "getDataType", "()Ljava/lang/String;", "getDestinationItemList", "getVerticalProperties", "()Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "getOriginalView", "()Lnet/one97/storefront/modal/sfcommon/View;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFVerticalDataModel {
    public static final int $stable = 8;
    private final String dataType;
    private final Object destinationItemList;
    private final View originalView;
    private final Object verticalData;
    private final SFJsonObject verticalProperties;

    public SFVerticalDataModel(Object obj, String dataType, Object obj2, SFJsonObject verticalProperties, View view) {
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(verticalProperties, "verticalProperties");
        this.verticalData = obj;
        this.dataType = dataType;
        this.destinationItemList = obj2;
        this.verticalProperties = verticalProperties;
        this.originalView = view;
    }

    public final String getDataType() {
        return this.dataType;
    }

    public final Object getDestinationItemList() {
        return this.destinationItemList;
    }

    public final View getOriginalView() {
        return this.originalView;
    }

    public final Object getVerticalData() {
        return this.verticalData;
    }

    public final SFJsonObject getVerticalProperties() {
        return this.verticalProperties;
    }
}
