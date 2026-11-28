package net.one97.storefront.utils;

import com.paytm.network.CJRCommonNetworkCall;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00018\u00002\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000e2\u000e\u0010\u0013\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lnet/one97/storefront/utils/ImageStateCallback;", "T", "Lnet/one97/storefront/utils/PulseImageCallback;", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "verticalID", "<init>", "(Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/String;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;)V", "resource", "LB7/LNd998w;", "dataSource", "", "onSuccess", "(Ljava/lang/Object;LB7/LNd998w;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "onError", "(Ljava/lang/Exception;)V", "Lnet/one97/storefront/modal/sfcommon/Item;", "getItem", "()Lnet/one97/storefront/modal/sfcommon/Item;", "Ljava/lang/String;", "getImageUrl", "()Ljava/lang/String;", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class ImageStateCallback<T> extends PulseImageCallback<T> {
    public static final int $stable = 8;
    private final String imageUrl;
    private final Item item;
    private final CJRCommonNetworkCall.VerticalId verticalID;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageStateCallback(Item item, String str, CJRCommonNetworkCall.VerticalId verticalId) {
        super(item, str == null ? "" : str, verticalId);
        Intrinsics.checkNotNullParameter(item, "item");
        this.item = item;
        this.imageUrl = str;
        this.verticalID = verticalId;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final Item getItem() {
        return this.item;
    }

    @Override // net.one97.storefront.utils.PulseImageCallback, B7.RFQ3AA8
    public void onError(Exception exception) {
        this.item.setImageDownloadState(1004);
        super.onError(exception);
    }

    @Override // net.one97.storefront.utils.PulseImageCallback, B7.RFQ3AA8
    public void onSuccess(T resource, B7.LNd998w dataSource) {
        this.item.setImageDownloadState(1003);
        super.onSuccess(resource, dataSource);
    }
}
