package p412nd;

import android.content.ComponentCallbacks2;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.VI3TfJlk;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.RkdvoZ;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.WRf.SMGb;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.home.LeftNavigationModel;
import net.one97.paytm.flyout.viewholder.FooterViewHolder;
import net.one97.paytm.flyout.viewholder.LogoutViewHolder;
import net.one97.paytm.flyout.viewmodel.LeftFlyoutViewModel;
import net.one97.paytm.landingpage.databinding.HomeDebugSettingsLayoutBinding;
import net.one97.paytm.landingpage.databinding.LeftNaviFooterLayoutBinding;
import net.one97.paytm.landingpage.databinding.LogoutLayoutBinding;
import net.one97.paytm.landingpage.databinding.ProfileContainerLayoutBinding;
import net.one97.paytm.landingpage.databinding.SecurityShieldLayoutBinding;
import net.one97.paytm.profilecard.entity.AAnYcst;
import net.one97.paytm.profilecard.viewmodel.ProfileCardViewModel;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.databinding.SfBlueStripBinding;
import net.one97.storefront.databinding.SfErrorLayoutBinding;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.view.viewholder.ErrorVH;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import p229he.GU39Hcg;
import p532rd.JQAVH;
import p532rd.Lx1jI;
import p532rd.RFQ3AA8;
import p532rd.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class MY3jR extends SFRVHybridAdapter {
    public final net.one97.paytm.profilecard.viewmodel.MY3jR gmzPK;
    public LeftFlyoutViewModel njNibPNp;
    public ProfileCardViewModel vo5p9AUA;
    public String zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(LeftFlyoutViewModel leftFlyoutViewModel, ProfileCardViewModel profileCardViewModel, net.one97.paytm.profilecard.viewmodel.MY3jR profileCardSingleton) {
        super(new p502qd.MY3jR());
        Intrinsics.checkNotNullParameter(leftFlyoutViewModel, "leftFlyoutViewModel");
        Intrinsics.checkNotNullParameter(profileCardViewModel, "profileCardViewModel");
        Intrinsics.checkNotNullParameter(profileCardSingleton, "profileCardSingleton");
        this.njNibPNp = leftFlyoutViewModel;
        this.vo5p9AUA = profileCardViewModel;
        this.gmzPK = profileCardSingleton;
        this.zYD7SXW6 = "v1";
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public void bindViewHolderFromVertical(RecyclerView.GMtmhHQ holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof W7Cnq5) {
            Objects.toString(this.gmzPK.sMxPLer());
            ((W7Cnq5) holder).n84TFkA9(this.gmzPK.sMxPLer());
            return;
        }
        if (holder instanceof Lx1jI) {
            Lx1jI lx1jI = (Lx1jI) holder;
            lx1jI.n84TFkA9(lx1jI);
            return;
        }
        if (holder instanceof FooterViewHolder) {
            FooterViewHolder footerViewHolder = (FooterViewHolder) holder;
            Object item = getItem(footerViewHolder.getBindingAdapterPosition());
            Intrinsics.checkNotNull(item, "null cannot be cast to non-null type net.one97.storefront.modal.sfcommon.View");
            footerViewHolder.eImdmIyv((View) item);
            return;
        }
        if (holder instanceof LogoutViewHolder) {
            LogoutViewHolder logoutViewHolder = (LogoutViewHolder) holder;
            logoutViewHolder.n84TFkA9(logoutViewHolder);
        } else if (holder instanceof JQAVH) {
            JQAVH jqavh = (JQAVH) holder;
            Object item2 = getItem(jqavh.getBindingAdapterPosition());
            jqavh.eImdmIyv(item2 instanceof AAnYcst ? (AAnYcst) item2 : null);
        }
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public int getItemViewTypeFromVertical(Object model, int i10) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (model instanceof LeftNavigationModel) {
            return 107;
        }
        if (model instanceof AAnYcst) {
            return 108;
        }
        if (model instanceof net.one97.paytm.profilecard.entity.MY3jR) {
            return 111;
        }
        return super.getItemViewTypeFromVertical(model, i10);
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public RecyclerView.GMtmhHQ getViewHolderFromVertical(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        switch (i10) {
            case 101:
                ComponentCallbacks2 hostActivity = CustomActionHelper.INSTANCE.getHostActivity(parent.getContext(), getCustomAction());
                if (hostActivity instanceof RkdvoZ) {
                    VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(parent, GU39Hcg.profile_container_layout);
                    Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
                    return new W7Cnq5((ProfileContainerLayoutBinding) viewBinding, this.vo5p9AUA, IMpOqqn.eszJ2B0a((RkdvoZ) hostActivity), getCustomAction(), getGaListener());
                }
                break;
            case 102:
                VI3TfJlk viewBinding2 = DataBindingUtils.getViewBinding(parent, GU39Hcg.logout_layout);
                Intrinsics.checkNotNullExpressionValue(viewBinding2, "getViewBinding(...)");
                return new LogoutViewHolder((LogoutLayoutBinding) viewBinding2, this.njNibPNp, getCustomAction());
            case 104:
                VI3TfJlk viewBinding3 = DataBindingUtils.getViewBinding(parent, GU39Hcg.security_shield_layout);
                Intrinsics.checkNotNullExpressionValue(viewBinding3, "getViewBinding(...)");
                return new Lx1jI((SecurityShieldLayoutBinding) viewBinding3, this.njNibPNp, getCustomAction());
            case 105:
                VI3TfJlk viewBinding4 = DataBindingUtils.getViewBinding(parent, GU39Hcg.left_navi_footer_layout);
                Intrinsics.checkNotNullExpressionValue(viewBinding4, "getViewBinding(...)");
                return new FooterViewHolder((LeftNaviFooterLayoutBinding) viewBinding4, getCustomAction());
            case 107:
                VI3TfJlk viewBinding5 = DataBindingUtils.getViewBinding(parent, GU39Hcg.sf_blue_strip);
                Intrinsics.checkNotNullExpressionValue(viewBinding5, "getViewBinding(...)");
                return new p532rd.MY3jR((SfBlueStripBinding) viewBinding5, getCustomAction());
            case 108:
                android.view.View viewInflate = LayoutInflater.from(parent.getContext()).inflate(GU39Hcg.home_flyout_logo_header, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                return new JQAVH(viewInflate, this.njNibPNp);
            case 111:
                VI3TfJlk viewBinding6 = DataBindingUtils.getViewBinding(parent, GU39Hcg.home_debug_settings_layout);
                Intrinsics.checkNotNullExpressionValue(viewBinding6, "getViewBinding(...)");
                return new RFQ3AA8((HomeDebugSettingsLayoutBinding) viewBinding6);
        }
        VI3TfJlk viewBinding7 = DataBindingUtils.getViewBinding(parent, GU39Hcg.sf_error_layout);
        Intrinsics.checkNotNullExpressionValue(viewBinding7, "getViewBinding(...)");
        return new ErrorVH((SfErrorLayoutBinding) viewBinding7, null, null, true);
    }

    public final void sMxPLer(String storefrontUiVersion) {
        Intrinsics.checkNotNullParameter(storefrontUiVersion, "storefrontUiVersion");
        this.zYD7SXW6 = storefrontUiVersion;
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public int getCustomViewItemType(String type, int i10) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (StringsKt.equals("logout_card", type, true)) {
            return 102;
        }
        if (StringsKt.equals("ppb_card", type, true)) {
            return 103;
        }
        if (StringsKt.equals(SMGb.GWJyOpEWCbRHTIx, type, true)) {
            return 105;
        }
        if (StringsKt.equals("security_shield", type, true)) {
            return 104;
        }
        if (StringsKt.equals("profile_card", type, true)) {
            return 101;
        }
        return super.getCustomViewItemType(type, i10);
    }
}
