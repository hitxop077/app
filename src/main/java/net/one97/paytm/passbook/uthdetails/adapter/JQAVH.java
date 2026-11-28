package net.one97.paytm.passbook.uthdetails.adapter;

import android.content.Context;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.TextAppearanceSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.Gyx10a;
import net.one97.paytm.passbook.U080F;
import net.one97.paytm.passbook.VI3TfJlk;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.NUIvmoc;
import net.one97.paytm.passbook.utility.UvR31Td;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class JQAVH extends RecyclerView.GU39Hcg {
    public boolean gmzPK;
    public ArrayList njNibPNp;
    public boolean vo5p9AUA;
    public Context xINpNt2d;
    public final Function1 zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.removeAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
            info.removeAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_LONG_CLICK);
            info.setClickable(false);
            info.setLongClickable(false);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View host, int i10, Bundle bundle) {
            Intrinsics.checkNotNullParameter(host, "host");
            if (i10 == 64) {
                host.sendAccessibilityEvent(SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE);
            }
            return super.performAccessibilityAction(host, i10, bundle);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ JQAVH gmzPK;
        public final TextView njNibPNp;
        public final TextView vo5p9AUA;

        /* JADX INFO: renamed from: net.one97.paytm.passbook.uthdetails.adapter.JQAVH$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1776MY3jR extends ClickableSpan {
            public final /* synthetic */ JQAVH njNibPNp;
            public final /* synthetic */ String vo5p9AUA;

            public C1776MY3jR(JQAVH jqavh, String str) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = str;
            }

            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                this.njNibPNp.uTIfLNK0().invoke(this.vo5p9AUA);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds2) {
                Intrinsics.checkNotNullParameter(ds2, "ds");
                Context context = this.njNibPNp.xINpNt2d;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                ds2.setColor(UvR31Td.dUI84(context, net.one97.paytm.passbook.Bv3FS.textPrimaryStrong));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(JQAVH jqavh, View view) {
            super(view.getRootView());
            Intrinsics.checkNotNullParameter(view, "view");
            this.gmzPK = jqavh;
            View viewFindViewById = view.findViewById(U080F.tvRefNo);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.njNibPNp = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(U080F.tvCopy);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.vo5p9AUA = (TextView) viewFindViewById2;
        }

        public final void bind(String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            if (data.length() > 0) {
                if (GTMLoader.eszJ2B0a.sgsBv()) {
                    JQAVH jqavh = this.gmzPK;
                    jqavh.jAM6dcNA(this.njNibPNp, this.vo5p9AUA, data, jqavh.mTWLV());
                } else {
                    n84TFkA9(this.njNibPNp, data, this.gmzPK.mTWLV());
                }
                TextView textView = this.njNibPNp;
                net.one97.paytm.passbook.utility.AAnYcst aAnYcst = net.one97.paytm.passbook.utility.AAnYcst.eszJ2B0a;
                String string = textView.getText().toString();
                Context context = this.gmzPK.xINpNt2d;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                String string2 = context.getString(Gyx10a.passbook_copy);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                textView.setContentDescription(aAnYcst.ivfTYNl(string, string2));
            }
        }

        public final void n84TFkA9(TextView textView, String str, boolean z10) {
            Context context = null;
            if (!z10) {
                NUIvmoc.gOqrBax(textView, str, false, 2, null);
                return;
            }
            Context context2 = this.gmzPK.xINpNt2d;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            int i10 = Gyx10a.passbook_copy;
            NUIvmoc.yiLiUsMh(textView, str + " " + context2.getString(i10), true);
            C1776MY3jR c1776MY3jR = new C1776MY3jR(this.gmzPK, str);
            Context context3 = this.gmzPK.xINpNt2d;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context3 = null;
            }
            int length = context3.getString(i10).length();
            CharSequence text = textView.getText();
            Intrinsics.checkNotNull(text, "null cannot be cast to non-null type android.text.Spannable");
            Spannable spannable = (Spannable) text;
            JQAVH jqavh = this.gmzPK;
            spannable.setSpan(c1776MY3jR, textView.getText().length() - length, textView.getText().length(), 33);
            Context context4 = jqavh.xINpNt2d;
            if (context4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context4 = null;
            }
            Context context5 = jqavh.xINpNt2d;
            if (context5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            } else {
                context = context5;
            }
            spannable.setSpan(new TextAppearanceSpan(context4, UvR31Td.rjljd6i(context, net.one97.paytm.passbook.Bv3FS.paytmTextAppearanceBodySemiBold)), textView.getText().length() - length, textView.getText().length(), 33);
            this.gmzPK.rJCQt16(textView);
        }
    }

    public /* synthetic */ JQAVH(ArrayList arrayList, boolean z10, boolean z11, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(arrayList, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11, function1);
    }

    public static final void rtsRj(JQAVH jqavh, String str, View view) {
        jqavh.zYD7SXW6.invoke(str);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: bsO5Vo, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.xINpNt2d = parent.getContext();
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(VI3TfJlk.row_reference_details, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new MY3jR(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    public final void jAM6dcNA(TextView textView, TextView textView2, final String str, boolean z10) {
        if (this.gmzPK) {
            textView.setText(str);
        } else {
            textView.setText(str + " ");
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setMaxLines(1);
        }
        if (z10) {
            textView2.setText(textView2.getContext().getString(Gyx10a.passbook_copy));
            textView2.setVisibility(0);
            textView2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.uthdetails.adapter.HicDZW
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    JQAVH.rtsRj(this.njNibPNp, str, view);
                }
            });
        }
    }

    public final boolean mTWLV() {
        return this.vo5p9AUA;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: n84TFkA9, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object obj = this.njNibPNp.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        holder.bind((String) obj);
    }

    public final void oyaOvpOs(ArrayList refIdsList) {
        Intrinsics.checkNotNullParameter(refIdsList, "refIdsList");
        this.njNibPNp.clear();
        this.njNibPNp = refIdsList;
        notifyDataSetChanged();
    }

    public final void rJCQt16(TextView textView) {
        textView.setAccessibilityDelegate(new AAnYcst());
    }

    public final Function1 uTIfLNK0() {
        return this.zYD7SXW6;
    }

    public JQAVH(ArrayList refIdsList, boolean z10, boolean z11, Function1 callback) {
        Intrinsics.checkNotNullParameter(refIdsList, "refIdsList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.njNibPNp = refIdsList;
        this.vo5p9AUA = z10;
        this.gmzPK = z11;
        this.zYD7SXW6 = callback;
    }
}
