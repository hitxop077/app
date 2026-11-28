package net.one97.storefront.view.viewholder;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.storefront.R;
import net.one97.storefront.databinding.TextHeaderBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFBindingAdaptersKt;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class TextHeaderVH extends ClickableRVChildViewHolder {
    private IGAHandlerListener gaListener;
    private final TextHeaderBinding textHeaderBinding;

    public TextHeaderVH(TextHeaderBinding textHeaderBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(textHeaderBinding, iGAHandlerListener, customAction);
        this.textHeaderBinding = textHeaderBinding;
        this.gaListener = iGAHandlerListener;
        if ("v2".equalsIgnoreCase(getStorefrontUIType())) {
            updateWidgetForV2Type();
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003f  */
    public static void setAlignment(TextView textView, String str, String str2) {
        byte b10;
        try {
            if (str == null) {
                textView.setTextAlignment(2);
                textView.setGravity(8388611);
                return;
            }
            String lowerCase = str.toLowerCase();
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != -1364013995) {
                if (iHashCode != 3317767) {
                    if (iHashCode == 108511772 && lowerCase.equals(SFConstants.RIGHT)) {
                        b10 = 0;
                    } else {
                        b10 = -1;
                    }
                } else if (lowerCase.equals(SFConstants.LEFT)) {
                    b10 = 2;
                } else {
                    b10 = -1;
                }
            } else if (lowerCase.equals(SFConstants.CENTER)) {
                b10 = 1;
            } else {
                b10 = -1;
            }
            if (b10 == 0) {
                if (str2.equalsIgnoreCase("v2")) {
                    return;
                }
                textView.setTextAlignment(3);
                textView.setGravity(8388613);
                return;
            }
            if (b10 != 1) {
                textView.setTextAlignment(2);
                textView.setGravity(8388611);
            } else {
                textView.setTextAlignment(4);
                textView.setGravity(17);
            }
        } catch (Exception e10) {
            textView.setTextAlignment(2);
            textView.setGravity(8388611);
            LogUtils.printStackTrace(e10);
        }
    }

    private void setGaImpression(View view) {
        handleGAImpression(view.mItems.get(0), 0);
    }

    public static void setHeaderBackground(android.view.View view, View view2) {
        String headerBgColor = (view2 == null || view2.getmMetaLayout() == null || TextUtils.isEmpty(view2.getmMetaLayout().getHeaderBgColor())) ? "#E0F5FD" : view2.getmMetaLayout().getHeaderBgColor();
        try {
            Drawable background = view.getBackground();
            if (background != null) {
                Drawable drawableMutate = background.mutate();
                if (drawableMutate instanceof GradientDrawable) {
                    ((GradientDrawable) drawableMutate).setColor(SFSColorUtils.getParsedColor(headerBgColor, view.getContext(), R.color.transparent));
                }
            }
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void setTextSize(TextView textView, String str, String str2) {
        int i10;
        int i11 = 12;
        int i12 = "v2".equalsIgnoreCase(str2) ? 12 : 18;
        if (str != null) {
            try {
                i10 = Integer.parseInt(str);
            } catch (Exception e10) {
                textView.setTextSize(1, i12);
                LogUtils.printStackTrace(e10);
                return;
            } finally {
                textView.setVisibility(0);
            }
        } else {
            i10 = -1;
        }
        if (i10 <= 0 || !str2.equalsIgnoreCase("v2") || i10 > 12) {
            i11 = i10;
        }
        textView.setTextSize(1, (i11 == -1 || textView.getText().length() <= 0) ? i12 : i11);
    }

    public static void setViewBg(android.view.View view, View view2) {
        if (view2.getmMetaLayout() == null || view2.getmMetaLayout().getBgColor() == null || TextUtils.isEmpty(view2.getmMetaLayout().getBgColor())) {
            view.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(view.getContext(), R.color.transparent));
        } else {
            view.setBackgroundColor(SFSColorUtils.getParsedColor(view2.getmMetaLayout().getBgColor(), view.getContext(), R.color.transparent));
        }
    }

    private void updateWidgetForV2Type() {
        this.textHeaderBinding.background.setVisibility(0);
        TextView textView = this.textHeaderBinding.header;
        textView.setVisibility(4);
        textView.setAllCaps(true);
        int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(7);
        textView.setPadding(textView.getPaddingLeft(), iOsx7Pl0E, textView.getPaddingRight(), iOsx7Pl0E);
        textView.setMaxWidth(p497q7.LNd998w.osx7Pl0E(200));
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        setParams(false);
        textView.setTypeface(p016ad.AAnYcst.eszJ2B0a.eszJ2B0a(textView.getContext(), p016ad.MY3jR.INTER_SEMI_BOLD));
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        super.doBinding(view);
        view.setGaData(getGAData());
        this.textHeaderBinding.setView(view);
        this.textHeaderBinding.setHandler(this);
        Item item = view.mItems.get(0);
        this.textHeaderBinding.setItem(item);
        setGaImpression(view);
        if (!getStorefrontUIType().equalsIgnoreCase("v2")) {
            SFBindingAdaptersKt.setText(this.textHeaderBinding.header, item);
            return;
        }
        if (item == null || ((item.getmName() == null || item.getmName().isEmpty()) && getViewAllLabel(view).isEmpty())) {
            this.textHeaderBinding.headerCContainer.setLayoutParams(new ConstraintLayout.LayoutParams(0, 0));
            return;
        }
        this.textHeaderBinding.headerCContainer.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        if (item.getmName() == null || TextUtils.isEmpty(item.getmName())) {
            this.textHeaderBinding.header.setText("");
        } else {
            this.textHeaderBinding.header.setText(item.getmName());
        }
        String textAlignment = item.getLayout() != null ? item.getLayout().getTextAlignment() : "";
        setAlignment(this.textHeaderBinding.header, textAlignment, getStorefrontUIType());
        if ((textAlignment == null || textAlignment.equalsIgnoreCase(SFConstants.CENTER) || getViewAllLabel(view).isEmpty()) && (!(textAlignment == null || item.getmName() == null || item.getmName().isEmpty()) || getViewAllLabel(view).isEmpty())) {
            this.textHeaderBinding.viewAll.setVisibility(8);
            return;
        }
        this.textHeaderBinding.viewAll.setVisibility(0);
        this.textHeaderBinding.viewAll.setMaxWidth(p497q7.LNd998w.osx7Pl0E(110));
        this.textHeaderBinding.viewAll.setContentDescription(getViewAllLabel(view) + " button");
        setParams(true);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder
    public String getViewAllLabel(View view) {
        if (view != null) {
            return (view.isValidVewAllData() || view.isShowOnlyViewAllData()) ? view.getViewTab().getLabel() : "";
        }
        return "";
    }

    public void setParams(boolean z10) {
        TextView textView = this.textHeaderBinding.header;
        int dimensionPixelSize = textView.getContext().getResources().getDimensionPixelSize(R.dimen.dimen_24);
        int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(6);
        if (textView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
            if (z10) {
                marginLayoutParams.setMargins(dimensionPixelSize, iOsx7Pl0E, 0, iOsx7Pl0E);
            } else {
                marginLayoutParams.setMargins(dimensionPixelSize, iOsx7Pl0E, dimensionPixelSize, iOsx7Pl0E);
            }
            textView.setLayoutParams(marginLayoutParams);
        }
        if (z10) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) textView.getLayoutParams();
            layoutParams.n84TFkA9 = R.id.end_barrier;
            textView.setLayoutParams(layoutParams);
        }
    }
}
