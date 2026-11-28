package net.one97.paytm.nativesdk.orflow.promo.view.nb;

import Kc.AAnYcst;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.DeviceInfoUtils;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.view.activity.SdkThemeUtils;
import net.one97.paytm.nativesdk.databinding.VhNbTopBankBinding;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoPayOptionAdapterParam;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001aR$\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/nb/PromoTopBanksAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Landroid/content/Context;", "mContext", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoPayOptionAdapterParam;", "Lkotlin/collections/ArrayList;", "mPayOptionItemList", "Landroid/view/View$OnClickListener;", "onClickListener", "<init>", "(Landroid/content/Context;Ljava/util/ArrayList;Landroid/view/View$OnClickListener;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "getItemCount", "()I", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;I)V", "Landroid/content/Context;", "Ljava/util/ArrayList;", "Landroid/view/View$OnClickListener;", "Lnet/one97/paytm/nativesdk/databinding/VhNbTopBankBinding;", "binding", "Lnet/one97/paytm/nativesdk/databinding/VhNbTopBankBinding;", "getBinding", "()Lnet/one97/paytm/nativesdk/databinding/VhNbTopBankBinding;", "setBinding", "(Lnet/one97/paytm/nativesdk/databinding/VhNbTopBankBinding;)V", "TopBankItemViewHolder", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PromoTopBanksAdapter extends RecyclerView.GU39Hcg {
    public static final int $stable = 8;
    public VhNbTopBankBinding binding;
    private final Context mContext;
    private final ArrayList<PromoPayOptionAdapterParam> mPayOptionItemList;
    private final View.OnClickListener onClickListener;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\n"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/nb/PromoTopBanksAdapter$TopBankItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Lnet/one97/paytm/nativesdk/databinding/VhNbTopBankBinding;", "binding", "<init>", "(Lnet/one97/paytm/nativesdk/orflow/promo/view/nb/PromoTopBanksAdapter;Lnet/one97/paytm/nativesdk/databinding/VhNbTopBankBinding;)V", "", "bindView", "()V", "Lnet/one97/paytm/nativesdk/databinding/VhNbTopBankBinding;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class TopBankItemViewHolder extends RecyclerView.GMtmhHQ {
        private final VhNbTopBankBinding binding;
        final /* synthetic */ PromoTopBanksAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TopBankItemViewHolder(PromoTopBanksAdapter promoTopBanksAdapter, VhNbTopBankBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = promoTopBanksAdapter;
            this.binding = binding;
        }

        public final void bindView() {
            Body body;
            Body body2;
            Object obj = this.this$0.mPayOptionItemList.get(getAdapterPosition());
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            PromoPayOptionAdapterParam promoPayOptionAdapterParam = (PromoPayOptionAdapterParam) obj;
            if (promoPayOptionAdapterParam.getData() == null || !(promoPayOptionAdapterParam.getData() instanceof PayChannelOptions)) {
                this.binding.flBgView.setBackgroundResource(R.drawable.avatar_initials_background);
                this.binding.flBgView.getBackground().setTint(SafeColors.color(this.this$0.mContext, AAnYcst.backgroundPrimaryWeak, R.color.pg_background_primary_weak));
                this.binding.emptyName.setVisibility(0);
                this.binding.ivSelected.setVisibility(8);
                this.binding.tvAppName.setVisibility(8);
                this.binding.ivAppIcon.setVisibility(8);
            } else {
                BaseDataModel data = promoPayOptionAdapterParam.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.PayChannelOptions");
                PayChannelOptions payChannelOptions = (PayChannelOptions) data;
                this.binding.tvAppName.setText(payChannelOptions.getChannelCode());
                String iconUrl = payChannelOptions.getIconUrl();
                if (iconUrl != null) {
                    PromoTopBanksAdapter promoTopBanksAdapter = this.this$0;
                    CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
                    if (!TextUtils.isEmpty((cjPayMethodResponse == null || (body2 = cjPayMethodResponse.getBody()) == null) ? null : body2.getIconBaseUrl())) {
                        VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = VVpVRy.dhljW.eszJ2B0a(promoTopBanksAdapter.mContext);
                        CJPayMethodResponse cjPayMethodResponse2 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
                        VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, ((cjPayMethodResponse2 == null || (body = cjPayMethodResponse2.getBody()) == null) ? null : body.getIconBaseUrl()) + iconUrl, null, 2, null), this.binding.ivAppIcon, null, 2, null);
                    }
                }
                this.binding.emptyName.setVisibility(8);
                this.binding.ivAppIcon.setVisibility(0);
                this.binding.tvAppName.setVisibility(0);
                if (promoPayOptionAdapterParam.isSelected()) {
                    this.binding.ivSelected.setImageDrawable(SdkThemeUtils.getDrawable(this.this$0.mContext, R.drawable.ic_selected_bank));
                    this.binding.ivSelected.setVisibility(0);
                    this.binding.tvAppName.setTypeface(null, 1);
                } else {
                    this.binding.ivSelected.setVisibility(8);
                    this.binding.flBgView.setBackgroundResource(R.drawable.native_circle_bg);
                    this.binding.tvAppName.setTypeface(null, 0);
                }
                this.binding.topBanksContainer.setTag(Integer.valueOf(getAdapterPosition()));
                this.binding.topBanksContainer.setOnClickListener(this.this$0.onClickListener);
            }
            Context context = this.this$0.mContext;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            int screenWidth = (DeviceInfoUtils.getScreenWidth(activity) - ((int) (120 * DeviceInfoUtils.getDensity(activity)))) / 5;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(screenWidth, screenWidth);
            layoutParams.bottomMargin = (int) (8 * DeviceInfoUtils.getDensity(activity));
            layoutParams.topMargin = (int) (10 * DeviceInfoUtils.getDensity(activity));
            this.binding.flBgView.setLayoutParams(layoutParams);
        }
    }

    public PromoTopBanksAdapter(Context mContext, ArrayList<PromoPayOptionAdapterParam> mPayOptionItemList, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mPayOptionItemList, "mPayOptionItemList");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.mContext = mContext;
        this.mPayOptionItemList = mPayOptionItemList;
        this.onClickListener = onClickListener;
    }

    public final VhNbTopBankBinding getBinding() {
        VhNbTopBankBinding vhNbTopBankBinding = this.binding;
        if (vhNbTopBankBinding != null) {
            return vhNbTopBankBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.mPayOptionItemList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ((TopBankItemViewHolder) holder).bindView();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        setBinding(VhNbTopBankBinding.bind(SdkThemeUtils.inflateSafely(this.mContext, R.layout.vh_nb_top_bank, parent, false)));
        return new TopBankItemViewHolder(this, getBinding());
    }

    public final void setBinding(VhNbTopBankBinding vhNbTopBankBinding) {
        Intrinsics.checkNotNullParameter(vhNbTopBankBinding, "<set-?>");
        this.binding = vhNbTopBankBinding;
    }
}
