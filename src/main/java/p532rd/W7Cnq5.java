package p532rd;

import android.view.View;
import androidx.lifecycle.O5Z56VT6;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.landingpage.databinding.ProfileContainerLayoutBinding;
import net.one97.paytm.profilecard.entity.LNd998w;
import net.one97.paytm.profilecard.entity.RFQ3AA8;
import net.one97.paytm.profilecard.uihelper.AliKj1I;
import net.one97.paytm.profilecard.viewmodel.ProfileCardViewModel;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolder;
import net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolderKt;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import p497q7.SFMiYa;
import p502qd.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class W7Cnq5 extends RecyclerView.GMtmhHQ implements IToolTipViewHolder {
    public final CustomAction gmzPK;
    public final ProfileContainerLayoutBinding njNibPNp;
    public final O5Z56VT6 vo5p9AUA;
    public AliKj1I xINpNt2d;
    public final IGAHandlerListener zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RFQ3AA8.values().length];
            try {
                iArr[RFQ3AA8.SHOW_QR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RFQ3AA8.LINK_BANK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W7Cnq5(ProfileContainerLayoutBinding binding, ProfileCardViewModel viewModel, O5Z56VT6 lifecycleScope, CustomAction customAction, IGAHandlerListener iGAHandlerListener) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        this.njNibPNp = binding;
        this.vo5p9AUA = lifecycleScope;
        this.gmzPK = customAction;
        this.zYD7SXW6 = iGAHandlerListener;
        SFUtils.getStorefrontUIType(customAction);
        this.xINpNt2d = new AliKj1I(binding, "profile_card", viewModel, null, SFUtils.getStorefrontUIType(customAction), CustomActionHelper.INSTANCE.getHostActivity(binding.getRoot().getContext(), customAction), customAction, iGAHandlerListener, 8, null);
    }

    @Override // net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolder
    public View getWidgetViewForTooltip(net.one97.storefront.modal.sfcommon.View view, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        return null;
    }

    public final void n84TFkA9(LNd998w profileData) {
        Pair pair;
        List<Item> items;
        List<Item> items2;
        Intrinsics.checkNotNullParameter(profileData, "profileData");
        this.xINpNt2d.wtGiK9b(profileData, this.vo5p9AUA);
        if (N1vNRFSd.eszJ2B0a.aXYSYCVY() && profileData.oZ7qYn() == RFQ3AA8.SHIMMER) {
            this.xINpNt2d.dhljW(this.vo5p9AUA);
        }
        if (profileData.yxejkub() == null || this.gmzPK == null) {
            return;
        }
        int i10 = MY3jR.eszJ2B0a[profileData.oZ7qYn().ordinal()];
        Object obj = null;
        if (i10 == 1) {
            net.one97.storefront.modal.sfcommon.View viewYxejkub = profileData.yxejkub();
            if (viewYxejkub != null && (items = viewYxejkub.getItems()) != null) {
                for (Object obj2 : items) {
                    if (StringsKt.equals(((Item) obj2).getTag(), SFMiYa.SOURCE_QRCODE, true)) {
                        obj = obj2;
                        break;
                    }
                }
                obj = (Item) obj;
            }
            pair = TuplesKt.to(obj, 0);
        } else if (i10 != 2) {
            pair = TuplesKt.to(null, 0);
        } else {
            net.one97.storefront.modal.sfcommon.View viewYxejkub2 = profileData.yxejkub();
            if (viewYxejkub2 != null && (items2 = viewYxejkub2.getItems()) != null) {
                for (Object obj3 : items2) {
                    if (StringsKt.equals(((Item) obj3).getTag(), "linkbank", true)) {
                        obj = obj3;
                        break;
                    }
                }
                obj = (Item) obj;
            }
            pair = TuplesKt.to(obj, 1);
        }
        Item item = (Item) pair.component1();
        int iIntValue = ((Number) pair.component2()).intValue();
        if (item != null) {
            RFQ3AA8 rfq3aa8OZ7qYn = profileData.oZ7qYn();
            item.getmName();
            HashMap<String, ArrayList<Item>> tooltipMap = item.getTooltipMap();
            Objects.toString(rfq3aa8OZ7qYn);
            Objects.toString(tooltipMap);
            item.setParentBindPosition(getAbsoluteAdapterPosition());
            IToolTipViewHolderKt.notifyItemRender(this, item, iIntValue, this.gmzPK);
        }
    }

    @Override // net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolder
    public View getWidgetViewForTooltip(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        HashMap<String, ArrayList<Item>> tooltipMap = item.getTooltipMap();
        item.getTag();
        item.toString();
        Objects.toString(tooltipMap);
        if (StringsKt.equals(SFMiYa.SOURCE_QRCODE, item.getTag(), true)) {
            return this.njNibPNp.qrCodeImageView;
        }
        if (StringsKt.equals("linkbank", item.getTag(), true)) {
            return this.njNibPNp.actionButton;
        }
        return null;
    }
}
