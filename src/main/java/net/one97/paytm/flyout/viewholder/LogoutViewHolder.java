package net.one97.paytm.flyout.viewholder;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Spannable;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.flyout.viewmodel.LeftFlyoutViewModel;
import net.one97.paytm.landingpage.databinding.LogoutLayoutBinding;
import net.one97.paytm.profilecard.utils.AAnYcst;
import net.one97.paytm.utils.ROakya;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.widgets.callback.CustomAction;
import p229he.JQAVH;
import p229he.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LogoutViewHolder extends RecyclerView.GMtmhHQ {
    public final LogoutLayoutBinding njNibPNp;
    public LeftFlyoutViewModel vo5p9AUA;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public LogoutViewHolder(LogoutLayoutBinding binding, LeftFlyoutViewModel viewModel, CustomAction customAction) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.njNibPNp = binding;
        this.vo5p9AUA = viewModel;
        binding.setVm(viewModel);
        CommonViewBindings.setTitleTextTheme(binding.tvWelcome, customAction);
        ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
        AppCompatTextView tvWelcome = binding.tvWelcome;
        Intrinsics.checkNotNullExpressionValue(tvWelcome, "tvWelcome");
        companion.setCustomFont(tvWelcome, binding.tvWelcome.getContext(), SFConstants.INTER_BOLD);
        AppCompatTextView appCompatTextView = binding.tvWelcome;
        ROakya rOakya = ROakya.TEXT_NEUTRAL_STRONG;
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int i10 = LNd998w.color_282828;
        appCompatTextView.setTextColor(ROakya.resolveColor$default(rOakya, context, i10, null, 4, null));
        AppCompatTextView appCompatTextView2 = binding.tvWelcomeSubtitle;
        ROakya rOakya2 = ROakya.TEXT_NEUTRAL_MEDIUM;
        Context context2 = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        appCompatTextView2.setTextColor(ROakya.resolveColor$default(rOakya2, context2, LNd998w.color_414244, null, 4, null));
        AppCompatTextView appCompatTextView3 = binding.lnProfileLogin;
        AAnYcst aAnYcst = new AAnYcst();
        Context context3 = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        ROakya rOakya3 = ROakya.BACKGROUND_PRIMARY_STRONG;
        Context context4 = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        appCompatTextView3.setBackground(AAnYcst.zDWsfFRp(aAnYcst, context3, ROakya.resolveColor$default(rOakya3, context4, LNd998w.color_004299, null, 4, null), p497q7.LNd998w.osx7Pl0E(40), 0, 0, 24, null));
        AppCompatTextView appCompatTextView4 = binding.lnProfileLogin;
        ROakya rOakya4 = ROakya.TEXT_UNIVERSAL_LIGHT;
        Context context5 = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        appCompatTextView4.setTextColor(ROakya.resolveColor$default(rOakya4, context5, LNd998w.color_ffffff, null, 4, null));
        AppCompatTextView appCompatTextView5 = binding.lnProfileSignup;
        Context context6 = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        appCompatTextView5.setTextColor(ROakya.resolveColor$default(rOakya, context6, i10, null, 4, null));
        AppCompatTextView appCompatTextView6 = binding.lnProfileLogin;
        ROakya rOakya5 = ROakya.SURFACE_1;
        Context context7 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        appCompatTextView6.setForeground(rOakya5.setCustomForeground(context7, Integer.valueOf(p497q7.LNd998w.osx7Pl0E(30))));
        AppCompatTextView appCompatTextView7 = binding.lnProfileSignup;
        Spanned spannedEszJ2B0a = wavr5b6k.AAnYcst.eszJ2B0a(binding.getRoot().getContext().getString(JQAVH.ln_dont_have_account) + " <a href=\"\">" + binding.getRoot().getContext().getString(JQAVH.ln_create_an_account) + "</a>", 63);
        Intrinsics.checkNotNull(spannedEszJ2B0a, "null cannot be cast to non-null type android.text.Spannable");
        Spannable spannable = (Spannable) spannedEszJ2B0a;
        Iterator it2 = ArrayIteratorKt.iterator(spannable.getSpans(0, spannable.length(), URLSpan.class));
        while (it2.hasNext()) {
            URLSpan uRLSpan = (URLSpan) it2.next();
            spannable.setSpan(new UnderlineSpan() { // from class: net.one97.paytm.flyout.viewholder.LogoutViewHolder$1$1
                @Override // android.text.style.UnderlineSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint tp2) {
                    Intrinsics.checkNotNullParameter(tp2, "tp");
                    tp2.setUnderlineText(false);
                    tp2.setTypeface(Typeface.create(SFConstants.INTER_REGULAR, 1));
                }
            }, spannable.getSpanStart(uRLSpan), spannable.getSpanEnd(uRLSpan), 0);
        }
        appCompatTextView7.setText(spannable);
        ROakya rOakya6 = ROakya.TEXT_NEUTRAL_STRONG;
        Context context8 = this.njNibPNp.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
        appCompatTextView7.setTextColor(ROakya.resolveColor$default(rOakya6, context8, LNd998w.color_8A101010, null, 4, null));
        ROakya rOakya7 = ROakya.TEXT_PRIMARY_STRONG;
        Context context9 = this.njNibPNp.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
        appCompatTextView7.setLinkTextColor(ROakya.resolveColor$default(rOakya7, context9, LNd998w.color_1576DB, null, 4, null));
        appCompatTextView7.setHighlightColor(0);
    }

    public final void n84TFkA9(LogoutViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }
}
