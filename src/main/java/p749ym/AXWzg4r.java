package p749ym;

import Yc.XbU7b;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.JQAVH;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.utility.imagelib.VVpVRy;
import fc6oya3h.RFQ3AA8;
import java.util.List;
import net.one97.paytm.GAJbYy;
import net.one97.paytm.R;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.view.activity.SdkThemeUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class AXWzg4r extends RecyclerView.GU39Hcg {
    public GAJbYy gmzPK;
    public Context njNibPNp;
    public List vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends RecyclerView.GMtmhHQ {
        public final View bBHqyf;
        public final TextView ca3iT;
        public final TextView dNE3s;
        public final TextView fdmP9GD;
        public final ImageView gmzPK;
        public final TextView i2VlO;
        public final TextView njNibPNp;
        public final TextView pz7TsV;
        public final TextView vo5p9AUA;
        public final TextView vskcqLTQ;
        public final ImageView xINpNt2d;
        public final CardView xnFvJEz;
        public final ImageView zYD7SXW6;
        public final LottieAnimationView zigsCJW;

        public AAnYcst(View view) {
            super(view);
            this.njNibPNp = (TextView) view.findViewById(R.id.txt_card_name);
            this.vo5p9AUA = (TextView) view.findViewById(R.id.txt_new_card);
            this.gmzPK = (ImageView) view.findViewById(R.id.iv_bank_icon);
            this.bBHqyf = view.findViewById(R.id.bank_logo_container);
            this.xnFvJEz = (CardView) view.findViewById(R.id.bank_logo_card);
            this.zYD7SXW6 = (ImageView) view.findViewById(R.id.saved_card_remove_menu);
            this.fdmP9GD = (TextView) view.findViewById(R.id.visa_enabled_msg);
            this.vskcqLTQ = (TextView) view.findViewById(R.id.txv_secure_now);
            this.pz7TsV = (TextView) view.findViewById(R.id.txv_coft_status);
            this.dNE3s = (TextView) view.findViewById(R.id.txv_coft_status_saved);
            this.i2VlO = (TextView) view.findViewById(R.id.tv_bank_name);
            this.ca3iT = (TextView) view.findViewById(R.id.txv_loader);
            this.xINpNt2d = (ImageView) view.findViewById(R.id.iv_saved_card_issuer);
            this.zigsCJW = (LottieAnimationView) view.findViewById(R.id.ltv_loadingg);
        }

        public void c1pvtY(p778zm.AAnYcst aAnYcst) {
            CardView cardView;
            String bankLogo;
            CardView cardView2;
            if (aAnYcst.getIsNewCardView()) {
                this.zYD7SXW6.setVisibility(8);
                this.pz7TsV.setVisibility(8);
                this.vskcqLTQ.setVisibility(8);
                this.fdmP9GD.setVisibility(8);
                this.njNibPNp.setVisibility(8);
                this.vo5p9AUA.setVisibility(0);
                this.vo5p9AUA.setText(AXWzg4r.this.njNibPNp.getString(R.string.pg_add_new_card));
                this.dNE3s.setVisibility(8);
                this.i2VlO.setVisibility(8);
                this.xINpNt2d.setVisibility(8);
                this.ca3iT.setVisibility(8);
                this.zigsCJW.setVisibility(8);
                this.gmzPK.setImageResource(R.drawable.ic_saved_card);
                View view = this.bBHqyf;
                if (view != null && (cardView = this.xnFvJEz) != null) {
                    AXWzg4r.rJCQt16(view, cardView, this.gmzPK, true);
                }
                if (aAnYcst.getIsDisable()) {
                    this.vo5p9AUA.setAlpha(0.5f);
                    this.gmzPK.setAlpha(0.5f);
                    return;
                } else {
                    this.vo5p9AUA.setAlpha(1.0f);
                    this.gmzPK.setAlpha(1.0f);
                    return;
                }
            }
            this.vo5p9AUA.setVisibility(8);
            String string = AXWzg4r.this.njNibPNp.getString(R.string.saved_payment_card_type_dc);
            if ("CC".equalsIgnoreCase(aAnYcst.getMPaymentmode())) {
                string = AXWzg4r.this.njNibPNp.getString(R.string.saved_payment_card_type_cc);
            }
            if (GTMLoader.pGHyP().mK94T(SDKConstants.KEY_GTM_PS_DELETE_DISABLE_OPTION_VISIBLE, true)) {
                this.zYD7SXW6.setVisibility(0);
            } else {
                this.zYD7SXW6.setVisibility(8);
            }
            this.njNibPNp.setVisibility(0);
            if (aAnYcst.getMBankname() != null) {
                this.njNibPNp.setText(string + " - " + aAnYcst.getMCardlastdigit());
            } else {
                this.njNibPNp.setText(string);
            }
            this.fdmP9GD.setText(GTMLoader.pGHyP().kHUok5hr(SDKConstants.KEY_VISA_ONE_CLICK_ENABLED, AXWzg4r.this.njNibPNp.getString(R.string.visa_oc_enabled)));
            if (TextUtils.isEmpty(aAnYcst.getMCardtype())) {
                this.xINpNt2d.setImageResource(R.drawable.ic_saved_card);
            } else {
                this.xINpNt2d.setVisibility(0);
                this.xINpNt2d.setImageResource(AXWzg4r.jAM6dcNA(aAnYcst.getMCardtype()));
            }
            this.vo5p9AUA.setAlpha(1.0f);
            this.gmzPK.setAlpha(1.0f);
            View view2 = this.bBHqyf;
            if (view2 != null && (cardView2 = this.xnFvJEz) != null) {
                AXWzg4r.rJCQt16(view2, cardView2, this.gmzPK, false);
            }
            if (aAnYcst.getIsCardCoft()) {
                this.ca3iT.setVisibility(8);
                this.zigsCJW.setVisibility(8);
                this.vskcqLTQ.setVisibility(8);
                if (aAnYcst.getTokenStatus() != null && aAnYcst.getTokenStatus().contains("ACTIVE")) {
                    this.pz7TsV.setVisibility(8);
                    this.dNE3s.setVisibility(0);
                } else if (aAnYcst.getTokenStatus() == null || aAnYcst.getTokenStatus().contains("INIT")) {
                    this.pz7TsV.setVisibility(0);
                    this.dNE3s.setVisibility(8);
                } else {
                    this.pz7TsV.setVisibility(0);
                    this.dNE3s.setVisibility(8);
                }
            } else if (aAnYcst.getIsProgress()) {
                this.ca3iT.setVisibility(0);
                this.ca3iT.setTextColor(XbU7b.eszJ2B0a.eszJ2B0a(AXWzg4r.this.njNibPNp, R.attr.textNeutralStrong, RFQ3AA8.eLbhX59K(AXWzg4r.this.njNibPNp, R.color.color_1d252d)));
                this.zigsCJW.setVisibility(0);
                this.zigsCJW.setAnimation("Payments-Loader.json");
                this.zigsCJW.setRepeatCount(100);
                this.zigsCJW.playAnimation();
                this.dNE3s.setVisibility(8);
                this.pz7TsV.setVisibility(8);
                this.vskcqLTQ.setVisibility(8);
            } else {
                this.ca3iT.setVisibility(8);
                this.zigsCJW.pauseAnimation();
                this.zigsCJW.setVisibility(8);
                this.pz7TsV.setVisibility(8);
                this.dNE3s.setVisibility(8);
                if (aAnYcst.getIsEligibleForCoft()) {
                    this.vskcqLTQ.setVisibility(0);
                } else {
                    this.vskcqLTQ.setVisibility(8);
                }
            }
            if (TextUtils.isEmpty(aAnYcst.getBankLogo())) {
                String mBankname = aAnYcst.getMBankname();
                if (mBankname != null && mBankname.contains("Bank")) {
                    mBankname = mBankname.replace("Bank", "");
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(SDKConstants.PS_BANK_LOGO_BASE_URL);
                sb2.append(mBankname != null ? mBankname.trim().toUpperCase() : "");
                sb2.append(".png");
                bankLogo = sb2.toString();
            } else {
                bankLogo = aAnYcst.getBankLogo();
            }
            VVpVRy.zPJpxWz(AXWzg4r.this.njNibPNp).pIeOLUO0(bankLogo).zPJpxWz(Integer.valueOf(R.drawable.ic_bank_default_icon)).aB0u11(Integer.valueOf(R.drawable.ic_bank_default_icon)).ivfTYNl(B7.AAnYcst.AUTOMATIC).oFBLnx7(this.gmzPK);
            this.i2VlO.setVisibility(0);
            if (!TextUtils.isEmpty(aAnYcst.getCustomDisplayName())) {
                this.i2VlO.setText(aAnYcst.getCustomDisplayName());
                return;
            }
            if (!TextUtils.isEmpty(aAnYcst.getInstOfficialName())) {
                this.i2VlO.setText(aAnYcst.getInstOfficialName());
                return;
            }
            if (aAnYcst.getMBankname() == null) {
                this.i2VlO.setVisibility(4);
            } else if (aAnYcst.getMBankname().contains("Bank")) {
                this.i2VlO.setText(aAnYcst.getMBankname());
            } else {
                this.i2VlO.setText(String.format("%s Bank", aAnYcst.getMBankname()));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public final /* synthetic */ AAnYcst njNibPNp;

        public MY3jR(AAnYcst aAnYcst) {
            this.njNibPNp = aAnYcst;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            p778zm.AAnYcst aAnYcst;
            if (this.njNibPNp.getBindingAdapterPosition() != -1) {
                int bindingAdapterPosition = this.njNibPNp.getBindingAdapterPosition();
                if (AXWzg4r.this.vo5p9AUA == null || (aAnYcst = (p778zm.AAnYcst) AXWzg4r.this.vo5p9AUA.get(bindingAdapterPosition)) == null) {
                    return;
                }
                AXWzg4r.this.gmzPK.rCZ0V(aAnYcst, bindingAdapterPosition);
            }
        }
    }

    public AXWzg4r(Context context, List list, GAJbYy gAJbYy) {
        this.njNibPNp = context;
        this.gmzPK = gAJbYy;
        this.vo5p9AUA = list;
    }

    public static int jAM6dcNA(String str) {
        if (TextUtils.isEmpty(str)) {
            return R.drawable.ic_saved_card;
        }
        String strTrim = str.trim();
        if (strTrim.equalsIgnoreCase("VISA") || strTrim.equalsIgnoreCase(SDKConstants.RUPAY)) {
            int cardImage = CardEmiUtils.getCardImage(strTrim);
            return cardImage != -1 ? cardImage : R.drawable.ic_saved_card;
        }
        if (strTrim.equalsIgnoreCase("MAESTRO")) {
            return R.drawable.maestro;
        }
        if (strTrim.equalsIgnoreCase("MASTERCARD") || strTrim.equalsIgnoreCase("Master")) {
            return R.drawable.mastercard_new;
        }
        if (strTrim.equalsIgnoreCase("Amex")) {
            return R.drawable.amex_logo;
        }
        return strTrim.equalsIgnoreCase("Diners") ? R.drawable.native_diners : R.drawable.ic_saved_card;
    }

    public static void rJCQt16(View view, CardView cardView, ImageView imageView, boolean z10) {
        Context context = view.getContext();
        ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        }
        if (z10) {
            view.setBackground(null);
            cardView.setCardBackgroundColor(0);
            cardView.setRadius(0.0f);
            layoutParams.width = -1;
            layoutParams.height = -1;
            cardView.setLayoutParams(layoutParams);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.dimen_10dp);
            imageView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
            return;
        }
        view.setBackgroundResource(R.drawable.bank_logo_circle_bg);
        cardView.setCardBackgroundColor(SafeColors.color(context, R.attr.backgroundUniversalLight, R.color.pg_background_universal_light));
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.dimen_32dp);
        layoutParams.width = dimensionPixelSize2;
        layoutParams.height = dimensionPixelSize2;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        cardView.setLayoutParams(layoutParams);
        cardView.setRadius(context.getResources().getDimension(R.dimen.dimen_18dp));
        imageView.setPadding(0, 0, 0, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: bsO5Vo, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AAnYcst aAnYcst, int i10) {
        aAnYcst.c1pvtY((p778zm.AAnYcst) this.vo5p9AUA.get(aAnYcst.getBindingAdapterPosition()));
    }

    public void c1pvtY(List list, boolean z10) {
        JQAVH.N1vNRFSd n1vNRFSdAXYSYCVY = JQAVH.aXYSYCVY(new I1KGSb0S(list, this.vo5p9AUA));
        this.vo5p9AUA.clear();
        this.vo5p9AUA.addAll(list);
        n1vNRFSdAXYSYCVY.zDWsfFRp(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.vo5p9AUA.size();
    }

    public final /* synthetic */ void n84TFkA9(AAnYcst aAnYcst, View view) {
        if (aAnYcst.getBindingAdapterPosition() != -1) {
            int bindingAdapterPosition = aAnYcst.getBindingAdapterPosition();
            List list = this.vo5p9AUA;
            if (list == null) {
                return;
            }
            p778zm.AAnYcst aAnYcst2 = (p778zm.AAnYcst) list.get(bindingAdapterPosition);
            if (!aAnYcst2.getIsNewCardView() || aAnYcst2.getIsDisable()) {
                return;
            }
            this.gmzPK.ahxwvx7();
        }
    }

    public final /* synthetic */ void oyaOvpOs(AAnYcst aAnYcst, View view) {
        int bindingAdapterPosition = aAnYcst.getBindingAdapterPosition();
        List list = this.vo5p9AUA;
        if (list == null) {
            return;
        }
        this.gmzPK.wAaBOFLE(view, ((p778zm.AAnYcst) list.get(bindingAdapterPosition)).getMCardtype());
    }

    public final /* synthetic */ void rtsRj(AAnYcst aAnYcst, View view) {
        if (aAnYcst.getBindingAdapterPosition() != -1) {
            int bindingAdapterPosition = aAnYcst.getBindingAdapterPosition();
            List list = this.vo5p9AUA;
            if (list == null) {
                return;
            }
            this.gmzPK.fdmP9GD(view, bindingAdapterPosition, (p778zm.AAnYcst) list.get(bindingAdapterPosition));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: sMxPLer, reason: merged with bridge method [inline-methods] */
    public AAnYcst onCreateViewHolder(ViewGroup viewGroup, int i10) {
        final AAnYcst aAnYcst = new AAnYcst(SdkThemeUtils.inflateSafely(this.njNibPNp, R.layout.layout_rv_saved_card, viewGroup, false));
        aAnYcst.vskcqLTQ.setOnClickListener(new MY3jR(aAnYcst));
        aAnYcst.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: ym.Gyx10a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.rtsRj(aAnYcst, view);
            }
        });
        aAnYcst.pz7TsV.setOnClickListener(new View.OnClickListener() { // from class: ym.NUIvmoc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.oyaOvpOs(aAnYcst, view);
            }
        });
        aAnYcst.itemView.setOnClickListener(new View.OnClickListener() { // from class: ym.O5Z56VT6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.n84TFkA9(aAnYcst, view);
            }
        });
        return aAnYcst;
    }
}
