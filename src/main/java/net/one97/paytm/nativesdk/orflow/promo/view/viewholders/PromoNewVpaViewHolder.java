package net.one97.paytm.nativesdk.orflow.promo.view.viewholders;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.view.activity.SdkThemeUtils;
import net.one97.paytm.nativesdk.databinding.VhPromoNewUpiBinding;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoPayOptionAdapterParam;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/viewholders/PromoNewVpaViewHolder;", "Lnet/one97/paytm/nativesdk/orflow/promo/view/viewholders/BaseViewHolder;", "Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoPayOptionAdapterParam;", "context", "Landroid/content/Context;", "binding", "Lnet/one97/paytm/nativesdk/databinding/VhPromoNewUpiBinding;", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/databinding/VhPromoNewUpiBinding;)V", "bindView", "", TooltipItemAddressModel.TYPE_ITEM, "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PromoNewVpaViewHolder extends BaseViewHolder<PromoPayOptionAdapterParam> {
    private final VhPromoNewUpiBinding binding;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/viewholders/PromoNewVpaViewHolder$Companion;", "", "<init>", "()V", "create", "Lnet/one97/paytm/nativesdk/orflow/promo/view/viewholders/PromoNewVpaViewHolder;", "context", "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PromoNewVpaViewHolder create(Context context, ViewGroup parent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(parent, "parent");
            VhPromoNewUpiBinding vhPromoNewUpiBindingBind = VhPromoNewUpiBinding.bind(SdkThemeUtils.inflateSafely(context, R.layout.vh_promo_new_upi, parent, false));
            Intrinsics.checkNotNull(vhPromoNewUpiBindingBind);
            return new PromoNewVpaViewHolder(context, vhPromoNewUpiBindingBind);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PromoNewVpaViewHolder(Context context, VhPromoNewUpiBinding binding) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(binding, "binding");
        View root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        super(context, root);
        this.binding = binding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$0(PromoNewVpaViewHolder promoNewVpaViewHolder, View view) {
        Editable text = promoNewVpaViewHolder.binding.etNewVPA.getText();
        if (text != null) {
            text.clear();
        }
        promoNewVpaViewHolder.binding.ivCross.setVisibility(8);
    }

    @Override // net.one97.paytm.nativesdk.orflow.promo.view.viewholders.BaseViewHolder
    public void bindView(final PromoPayOptionAdapterParam item) {
        if (item == null) {
            return;
        }
        if (item.isSelected()) {
            this.binding.tvNewVPATitle.setTypeface(Typeface.DEFAULT_BOLD);
            this.binding.etNewVPA.setVisibility(0);
            this.binding.etNewVPA.requestFocus();
            ViewKeyboardUtils.sendKeyboardListenerBroadcast(SDKConstants.KEY_REGISTER_KEYBOARD_LISTENER, getMContext());
            this.binding.cardInputTitle.setVisibility(0);
            String inputError = item.getInputError();
            String promoErrorMessage = item.getPromoErrorMessage();
            String nonPromoErrorMessage = item.getNonPromoErrorMessage();
            this.binding.etNewVPA.setText(item.getUpiAddress());
            item.setInputError(inputError);
            item.setPromoErrorMessage(promoErrorMessage);
            item.setNonPromoErrorMessage(nonPromoErrorMessage);
        } else {
            this.binding.tvNewVPATitle.setTypeface(Typeface.DEFAULT);
            this.binding.etNewVPA.clearFocus();
            ViewKeyboardUtils.sendKeyboardListenerBroadcast(SDKConstants.KEY_UNREGISTER_KEYBOARD_LISTENER, getMContext());
            this.binding.etNewVPA.setVisibility(8);
            this.binding.etNewVPA.setText("");
            this.binding.cardInputTitle.setVisibility(8);
            item.setInputError(null);
            item.setPromoErrorMessage(null);
            item.setNonPromoErrorMessage(null);
            item.setUpiAddress(null);
        }
        this.binding.radioButton.setChecked(item.isSelected());
        this.binding.tvNewVPATitle.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.viewholders.PromoNewVpaViewHolder.bindView.1
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                Context mContext;
                int i10;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                if (PromoNewVpaViewHolder.this.binding.radioButton.isChecked()) {
                    mContext = PromoNewVpaViewHolder.this.getMContext();
                    i10 = R.string.pg_selected;
                } else {
                    mContext = PromoNewVpaViewHolder.this.getMContext();
                    i10 = R.string.pg_not_selected;
                }
                String string = mContext.getString(i10);
                Intrinsics.checkNotNull(string);
                info.setText(((Object) PromoNewVpaViewHolder.this.binding.tvNewVPATitle.getText()) + " " + string);
            }
        });
        this.binding.newVPAContainer.setTag(Integer.valueOf(getAdapterPosition()));
        this.binding.newVPAContainer.setOnClickListener(getMOnClickListener());
        this.binding.radioButton.setTag(Integer.valueOf(getAdapterPosition()));
        if (TextUtils.isEmpty(item.getInputError())) {
            this.binding.etNewVPA.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(getMContext(), R.drawable.edit_text_blue_line));
            this.binding.tvInputError.setVisibility(8);
        } else {
            this.binding.etNewVPA.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(getMContext(), R.drawable.edit_text_error_line));
            this.binding.tvInputError.setVisibility(0);
            this.binding.tvErrorMessage.setVisibility(8);
            this.binding.tvInputError.setText(item.getInputError());
        }
        if (!TextUtils.isEmpty(item.getNonPromoErrorMessage())) {
            item.setPromoErrorMessage(item.getNonPromoErrorMessage());
        }
        if (TextUtils.isEmpty(item.getPromoErrorMessage())) {
            this.binding.tvErrorMessage.setVisibility(8);
        } else {
            this.binding.tvErrorMessage.setText(item.getPromoErrorMessage());
            this.binding.tvErrorMessage.setVisibility(0);
        }
        this.binding.etNewVPA.addTextChangedListener(new TextWatcher() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.viewholders.PromoNewVpaViewHolder.bindView.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s10) {
                String string;
                item.setUpiAddress((s10 == null || (string = s10.toString()) == null) ? null : StringsKt.trim((CharSequence) string).toString());
                String upiAddress = item.getUpiAddress();
                Intrinsics.checkNotNullExpressionValue(upiAddress, "getUpiAddress(...)");
                if (upiAddress.length() > 0) {
                    this.binding.ivCross.setVisibility(0);
                    this.binding.cardInputTitle.setVisibility(0);
                } else {
                    this.binding.ivCross.setVisibility(8);
                    this.binding.cardInputTitle.setVisibility(4);
                }
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s10, int start, int before, int count) {
                this.binding.tvErrorMessage.setVisibility(8);
                this.binding.tvInputError.setVisibility(8);
                if (!TextUtils.isEmpty(item.getInputError())) {
                    item.setInputError(null);
                    this.binding.etNewVPA.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this.getMContext(), R.drawable.edit_text_blue_line));
                }
                item.setPromoErrorMessage(null);
                item.setNonPromoErrorMessage(null);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s10, int start, int count, int after) {
            }
        });
        this.binding.ivCross.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.viewholders.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PromoNewVpaViewHolder.bindView$lambda$0(this.njNibPNp, view);
            }
        });
        this.binding.etNewVPA.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.viewholders.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PromoNewVpaViewHolder.bindView$lambda$1(view);
            }
        });
        this.binding.etNewVPA.setOnKeyListener(new View.OnKeyListener() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.viewholders.PromoNewVpaViewHolder.bindView.5
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View v10, int keyCode, KeyEvent event) {
                if (keyCode != 66) {
                    return false;
                }
                ViewKeyboardUtils.hideKeyboard(PromoNewVpaViewHolder.this.binding.etNewVPA, PromoNewVpaViewHolder.this.getMContext());
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$1(View view) {
    }
}
