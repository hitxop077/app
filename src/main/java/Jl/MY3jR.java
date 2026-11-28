package Jl;

import android.os.Bundle;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.paytm.utility.RoboTextView;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.recharge.NUIvmoc;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;
import p562sd.W7Cnq5;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0001*B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006+"}, d2 = {"LJl/MY3jR;", "Lsd/W7Cnq5;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "v", "onClick", "(Landroid/view/View;)V", "", "njNibPNp", "Ljava/lang/String;", "mTitle", "vo5p9AUA", "mTermAndConditions", "Landroid/widget/ImageView;", "gmzPK", "Landroid/widget/ImageView;", SFConstants.CLOSE_BUTTON, "Landroid/widget/TextView;", "zYD7SXW6", "Landroid/widget/TextView;", "title", "Landroid/widget/LinearLayout;", "xINpNt2d", "Landroid/widget/LinearLayout;", "offer_txt_container", "fdmP9GD", "MY3jR", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MY3jR extends W7Cnq5 implements View.OnClickListener {
    public static final String vskcqLTQ = MY3jR.class.getSimpleName();

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public ImageView close_button;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String mTitle;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String mTermAndConditions;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public LinearLayout offer_txt_container;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextView title;

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        ImageView imageView = this.close_button;
        if (Intrinsics.areEqual(numValueOf, imageView != null ? Integer.valueOf(imageView.getId()) : null)) {
            dismiss();
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, NUIvmoc.CustomOredrSummaryBottomSheetDialogTheme);
        if (getArguments() != null) {
            this.mTitle = requireArguments().getString(SFMiYa.TNC_TITLE);
            this.mTermAndConditions = requireArguments().getString(SFMiYa.TNC_TEXT);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(net.one97.paytm.recharge.SFMiYa.v8_offers_terms_condition, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        List listEmptyList;
        String strSubstring;
        Intrinsics.checkNotNullParameter(view, "view");
        this.close_button = (ImageView) view.findViewById(VVpVRy.close_button);
        this.title = (TextView) view.findViewById(VVpVRy.title);
        this.offer_txt_container = (LinearLayout) view.findViewById(VVpVRy.offer_txt_container);
        TextView textView = this.title;
        if (textView != null) {
            String str = this.mTitle;
            if (str == null) {
                str = "";
            }
            textView.setText(str);
        }
        ImageView imageView = this.close_button;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        try {
            String strSubstring2 = this.mTermAndConditions;
            if ((strSubstring2 != null ? strSubstring2.length() : 0) > 4) {
                String str2 = qYkcJkCHDCbfS.FRMgVN;
                if (strSubstring2 != null) {
                    strSubstring = strSubstring2.substring(0, 4);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, str2);
                } else {
                    strSubstring = null;
                }
                if (StringsKt.equals$default(strSubstring, "<br>", false, 2, null)) {
                    if (strSubstring2 != null) {
                        Intrinsics.checkNotNull(strSubstring2);
                        strSubstring2 = strSubstring2.substring(4, strSubstring2.length());
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, str2);
                    } else {
                        strSubstring2 = null;
                    }
                }
            }
            String str3 = strSubstring2;
            String strReplace$default = str3 != null ? StringsKt.replace$default(str3, "<br><br>", "<br>", false, 4, (Object) null) : null;
            if (!(strReplace$default != null && StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) "<br>", false, 2, (Object) null))) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(net.one97.paytm.recharge.SFMiYa.recharge_offer_list_item_layout, (ViewGroup) null);
                View viewFindViewById = viewInflate.findViewById(VVpVRy.offer_details_text);
                RoboTextView roboTextView = viewFindViewById instanceof RoboTextView ? (RoboTextView) viewFindViewById : null;
                if (roboTextView != null) {
                    roboTextView.setText(strReplace$default);
                }
                LinearLayout linearLayout = this.offer_txt_container;
                if (linearLayout != null) {
                    linearLayout.addView(viewInflate);
                    return;
                }
                return;
            }
            List<String> listSplit = new Regex("<br>").split(strReplace$default, 0);
            if (listSplit.isEmpty()) {
                listEmptyList = CollectionsKt.emptyList();
                break;
            }
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (!(listIterator.previous().length() == 0)) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                    break;
                }
            }
            for (String str4 : (String[]) listEmptyList.toArray(new String[0])) {
                View viewInflate2 = LayoutInflater.from(getContext()).inflate(net.one97.paytm.recharge.SFMiYa.recharge_offer_list_item_layout, (ViewGroup) null);
                View viewFindViewById2 = viewInflate2.findViewById(VVpVRy.offer_details_text);
                RoboTextView roboTextView2 = viewFindViewById2 instanceof RoboTextView ? (RoboTextView) viewFindViewById2 : null;
                if (roboTextView2 != null) {
                    roboTextView2.setText(Html.fromHtml(str4, 0));
                }
                if (roboTextView2 != null) {
                    roboTextView2.setMovementMethod(LinkMovementMethod.getInstance());
                }
                LinearLayout linearLayout2 = this.offer_txt_container;
                if (linearLayout2 != null) {
                    linearLayout2.addView(viewInflate2);
                }
            }
        } catch (NullPointerException e10) {
            CJRRechargeUtilities.INSTANCE.debugLogExceptions(e10);
        }
    }
}
