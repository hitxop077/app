package net.one97.paytm.postpaymentsdk.view.custom;

import android.content.Context;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener;
import net.one97.paytm.postpaymentsdk.helper.PostPaymentAppCommunicator;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.storefront.listeners.IFragmentProvider;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.fragment.SFBaseFragment;
import net.one97.storefront.view.fragment.SFMenuItemFragment;
import net.one97.storefront.widgets.callback.VerticalVHClickListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/view/custom/IulfvIP;", "Lnet/one97/storefront/view/fragment/SFMenuItemFragment;", "Lnet/one97/storefront/listeners/IFragmentProvider;", "<init>", "()V", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "Lnet/one97/storefront/widgets/callback/VerticalVHClickListener;", "getCustomClickListener", "()Lnet/one97/storefront/widgets/callback/VerticalVHClickListener;", "Lnet/one97/storefront/view/fragment/SFBaseFragment;", "getSFFragment", "()Lnet/one97/storefront/view/fragment/SFBaseFragment;", "njNibPNp", "Landroid/content/Context;", "mContext", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IulfvIP extends SFMenuItemFragment implements IFragmentProvider {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Context mContext;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements VerticalVHClickListener {
        public MY3jR() {
        }

        @Override // net.one97.storefront.widgets.callback.VerticalVHClickListener
        public boolean onItemClick(Item item, int i10) throws wndzh.MY3jR {
            IPostPaymentListener ppsListener;
            Intrinsics.checkNotNullParameter(item, "item");
            item.getTag();
            IPostPaymentListener ppsListener2 = PostPaymentAppCommunicator.getPpsListener();
            Context context = null;
            PostPaymentTransactionUIDataModel pPSTerminalDataModel = ppsListener2 != null ? ppsListener2.getPPSTerminalDataModel() : null;
            if (pPSTerminalDataModel != null) {
                net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                Context context2 = IulfvIP.this.mContext;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContext");
                    context2 = null;
                }
                o5z56vt6.o8XBpFs(context2, item.getTag(), i10, pPSTerminalDataModel);
                IulfvIP.this.getTag();
            } else {
                net.one97.paytm.postpaymentsdk.util.RFQ3AA8 rfq3aa8 = net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a;
                Context context3 = IulfvIP.this.mContext;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContext");
                    context3 = null;
                }
                net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(rfq3aa8, context3, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "SFPPSMenuFragment: dataModel is NULL for item tag: " + item.getTag() + ", position: " + i10, null, null, null, 48, null);
            }
            if (!Wk.MY3jR.eszJ2B0a.baBvqf().contains(item.getTag())) {
                item.getTag();
                return false;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String url = item.getUrl();
            Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
            String str = String.format(url, Arrays.copyOf(new Object[]{pPSTerminalDataModel != null ? pPSTerminalDataModel.getTxnId() : null, pPSTerminalDataModel != null ? pPSTerminalDataModel.getTimeStamp() : null}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            item.getTag();
            if (PostPaymentAppCommunicator.INSTANCE != null && (ppsListener = PostPaymentAppCommunicator.getPpsListener()) != null) {
                Context context4 = IulfvIP.this.mContext;
                if (context4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContext");
                } else {
                    context = context4;
                }
                ppsListener.checkDeepLinking(context, str);
            }
            IulfvIP.this.dismissWithSlideDown();
            return true;
        }

        @Override // net.one97.storefront.widgets.callback.VerticalVHClickListener
        public boolean onLocalVerticalViewAllClick(View view, String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            return false;
        }

        @Override // net.one97.storefront.widgets.callback.VerticalVHClickListener
        public boolean onToggleClick(Item item, int i10, boolean z10) {
            Intrinsics.checkNotNullParameter(item, "item");
            return false;
        }
    }

    @Override // net.one97.storefront.view.fragment.SFMenuItemFragment
    public VerticalVHClickListener getCustomClickListener() {
        return new MY3jR();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.mContext = context;
    }

    @Override // net.one97.storefront.listeners.IFragmentProvider
    public SFBaseFragment getSFFragment() {
        return this;
    }
}
