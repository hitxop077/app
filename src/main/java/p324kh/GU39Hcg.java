package p324kh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.google.android.material.card.MaterialCardView;
import net.one97.paytm.design.element.PaytmTextView;
import net.one97.paytm.design.v3.components.PaytmCheckBoxV3;
import net.one97.paytm.design.v3.components.PaytmRadioButtonV3;
import net.one97.paytm.passbook.U080F;
import net.one97.paytm.passbook.VI3TfJlk;
import net.one97.paytm.passbook.utility.PbDateEntryView;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class GU39Hcg implements MY3jR {
    public final PaytmTextView bBHqyf;
    public final View ca3iT;
    public final MaterialCardView dNE3s;
    public final PbDateEntryView fdmP9GD;
    public final View gmzPK;
    public final PaytmRadioButtonV3 i2VlO;
    public final ConstraintLayout njNibPNp;
    public final AppCompatImageView pz7TsV;
    public final Barrier vo5p9AUA;
    public final Group vskcqLTQ;
    public final View xINpNt2d;
    public final AppCompatTextView xnFvJEz;
    public final PaytmCheckBoxV3 zYD7SXW6;
    public final PbDateEntryView zigsCJW;

    public GU39Hcg(ConstraintLayout constraintLayout, Barrier barrier, View view, PaytmCheckBoxV3 paytmCheckBoxV3, View view2, PbDateEntryView pbDateEntryView, Group group, AppCompatImageView appCompatImageView, MaterialCardView materialCardView, PaytmRadioButtonV3 paytmRadioButtonV3, PbDateEntryView pbDateEntryView2, View view3, PaytmTextView paytmTextView, AppCompatTextView appCompatTextView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = barrier;
        this.gmzPK = view;
        this.zYD7SXW6 = paytmCheckBoxV3;
        this.xINpNt2d = view2;
        this.fdmP9GD = pbDateEntryView;
        this.vskcqLTQ = group;
        this.pz7TsV = appCompatImageView;
        this.dNE3s = materialCardView;
        this.i2VlO = paytmRadioButtonV3;
        this.zigsCJW = pbDateEntryView2;
        this.ca3iT = view3;
        this.bBHqyf = paytmTextView;
        this.xnFvJEz = appCompatTextView;
    }

    public static GU39Hcg eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(VI3TfJlk.pb_layout_subfilter_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static GU39Hcg eszJ2B0a(View view) {
        View viewEszJ2B0a;
        View viewEszJ2B0a2;
        View viewEszJ2B0a3;
        int i10 = U080F.barrier;
        Barrier barrier = (Barrier) AAnYcst.eszJ2B0a(view, i10);
        if (barrier != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = U080F.borderView))) != null) {
            i10 = U080F.checkbox;
            PaytmCheckBoxV3 paytmCheckBoxV3 = (PaytmCheckBoxV3) AAnYcst.eszJ2B0a(view, i10);
            if (paytmCheckBoxV3 != null && (viewEszJ2B0a2 = AAnYcst.eszJ2B0a(view, (i10 = U080F.divider))) != null) {
                i10 = U080F.endDateLayout;
                PbDateEntryView pbDateEntryView = (PbDateEntryView) AAnYcst.eszJ2B0a(view, i10);
                if (pbDateEntryView != null) {
                    i10 = U080F.group_date_range;
                    Group group = (Group) AAnYcst.eszJ2B0a(view, i10);
                    if (group != null) {
                        i10 = U080F.iv_bank_icon;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                        if (appCompatImageView != null) {
                            i10 = U080F.note_card;
                            MaterialCardView materialCardView = (MaterialCardView) AAnYcst.eszJ2B0a(view, i10);
                            if (materialCardView != null) {
                                i10 = U080F.radio_button;
                                PaytmRadioButtonV3 paytmRadioButtonV3 = (PaytmRadioButtonV3) AAnYcst.eszJ2B0a(view, i10);
                                if (paytmRadioButtonV3 != null) {
                                    i10 = U080F.startDateLayout;
                                    PbDateEntryView pbDateEntryView2 = (PbDateEntryView) AAnYcst.eszJ2B0a(view, i10);
                                    if (pbDateEntryView2 != null && (viewEszJ2B0a3 = AAnYcst.eszJ2B0a(view, (i10 = U080F.tempView))) != null) {
                                        i10 = U080F.tv_filter_note;
                                        PaytmTextView paytmTextView = (PaytmTextView) AAnYcst.eszJ2B0a(view, i10);
                                        if (paytmTextView != null) {
                                            i10 = U080F.tv_filter_title;
                                            AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                            if (appCompatTextView != null) {
                                                return new GU39Hcg((ConstraintLayout) view, barrier, viewEszJ2B0a, paytmCheckBoxV3, viewEszJ2B0a2, pbDateEntryView, group, appCompatImageView, materialCardView, paytmRadioButtonV3, pbDateEntryView2, viewEszJ2B0a3, paytmTextView, appCompatTextView);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
