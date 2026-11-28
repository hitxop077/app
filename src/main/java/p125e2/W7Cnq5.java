package p125e2;

import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.Jg4Z0Io9;
import com.paytm.android.chat.JmXmcSi;
import com.paytm.android.chat.LksRT6;
import com.paytm.android.chat.utils.ItX6BnZf;
import com.paytm.android.chat.utils.N1vNRFSd;
import com.paytm.android.chat.view.AmountInputLayout;
import com.paytm.utility.RoboTextView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class W7Cnq5 {
    public final Toolbar aXYSYCVY;
    public final ImageView dUI84;
    public final AppBarLayout eLbhX59K;
    public final View eszJ2B0a;
    public final RoboTextView ivfTYNl;
    public final TextView oZ7qYn;
    public final TextInputEditText osx7Pl0E;
    public final CollapsingToolbarLayout rjljd6i;
    public final AmountInputLayout zDWsfFRp;

    public W7Cnq5(View parentLayout) {
        Intrinsics.checkNotNullParameter(parentLayout, "parentLayout");
        this.eszJ2B0a = parentLayout;
        View viewFindViewById = parentLayout.findViewById(JmXmcSi.toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.aXYSYCVY = (Toolbar) viewFindViewById;
        View viewFindViewById2 = parentLayout.findViewById(JmXmcSi.appBarLayout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.eLbhX59K = (AppBarLayout) viewFindViewById2;
        View viewFindViewById3 = parentLayout.findViewById(JmXmcSi.collapsingToolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) viewFindViewById3;
        this.rjljd6i = collapsingToolbarLayout;
        View viewInflate = LayoutInflater.from(collapsingToolbarLayout.getContext()).inflate(Jg4Z0Io9.chat_header_split_page, (ViewGroup) collapsingToolbarLayout, false);
        collapsingToolbarLayout.removeAllViews();
        collapsingToolbarLayout.addView(viewInflate);
        View viewFindViewById4 = viewInflate.findViewById(JmXmcSi.etAmountSplit);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.zDWsfFRp = (AmountInputLayout) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(JmXmcSi.tvRupeeSymbol);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.ivfTYNl = (RoboTextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(JmXmcSi.ivGreenTick);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.dUI84 = (ImageView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(JmXmcSi.etGroupNameSplit);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.osx7Pl0E = (TextInputEditText) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(JmXmcSi.tvYouPaidTitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.oZ7qYn = (TextView) viewFindViewById8;
    }

    public final AppBarLayout aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final void dUI84(String title, String subtitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        this.aXYSYCVY.setTitle(title);
        this.aXYSYCVY.setSubtitle(subtitle);
    }

    public final TextInputEditText eLbhX59K() {
        return this.osx7Pl0E;
    }

    public final AmountInputLayout eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public final RoboTextView ivfTYNl() {
        return this.ivfTYNl;
    }

    public final void oZ7qYn(boolean z10) {
        this.osx7Pl0E.setVisibility(z10 ? 0 : 8);
        this.zDWsfFRp.setTouchEnable(z10);
        this.osx7Pl0E.setFocusable(z10);
        this.osx7Pl0E.setFocusableInTouchMode(z10);
    }

    public final void osx7Pl0E(boolean z10, boolean z11, boolean z12, double d10, String splitName) {
        Intrinsics.checkNotNullParameter(splitName, "splitName");
        this.dUI84.setVisibility(z11 ? 0 : 8);
        this.zDWsfFRp.setTouchEnable(z10 && !z11);
        this.osx7Pl0E.setFocusable(z10 && z12);
        this.osx7Pl0E.setFocusableInTouchMode(z10 && z12);
        this.osx7Pl0E.addTextChangedListener(new AAnYcst());
        this.osx7Pl0E.addTextChangedListener(new MY3jR());
        this.osx7Pl0E.setFilters(new InputFilter[]{N1vNRFSd.zDWsfFRp(), new InputFilter.LengthFilter(25)});
        if (d10 == 0.0d) {
            this.zDWsfFRp.setAmount(null);
            this.zDWsfFRp.requestFocus();
        } else {
            this.zDWsfFRp.setAmount(ItX6BnZf.aXYSYCVY(d10, 0, null, 3, null));
        }
        this.osx7Pl0E.setText(splitName);
        TextView textView = this.oZ7qYn;
        textView.setText(textView.getContext().getString(z11 ? LksRT6.chat_you_paid : LksRT6.chat_total_amount));
    }

    public final void rjljd6i(ActionBar actionBar, Function1 setSupportActionBar) {
        Intrinsics.checkNotNullParameter(setSupportActionBar, "setSupportActionBar");
        setSupportActionBar.invoke(this.aXYSYCVY);
        if (actionBar != null) {
            actionBar.gA0EO(true);
        }
        setSupportActionBar.invoke(this.aXYSYCVY);
    }

    public final Toolbar zDWsfFRp() {
        return this.aXYSYCVY;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements TextWatcher {
        public AAnYcst() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (charSequence == null || charSequence.length() == 0) {
                W7Cnq5.this.eLbhX59K().setHint(W7Cnq5.this.eLbhX59K().getContext().getString(LksRT6.chat_split_payment_hint));
            } else {
                W7Cnq5.this.eLbhX59K().setHint("");
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements TextWatcher {
        public MY3jR() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            Bv3FS.n84TFkA9(W7Cnq5.this.eLbhX59K(), 0, 1, null);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
