package Fh;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.design.v3.components.PaytmCheckBoxV3;
import net.one97.paytm.design.v3.components.PaytmRadioButtonV3;
import net.one97.paytm.passbook.beans.searchFilterV2.DateRange;
import net.one97.paytm.passbook.beans.searchFilterV2.UthFilter;
import net.one97.paytm.passbook.utility.PbDateEntryView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class GMtmhHQ extends androidx.recyclerview.widget.Gyx10a {
    public RadioButton gmzPK;
    public final UthFilter njNibPNp;
    public H8UuVVi vo5p9AUA;
    public static final MY3jR zYD7SXW6 = new MY3jR(null);
    public static final int xINpNt2d = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.GMtmhHQ {
        public final p324kh.GU39Hcg njNibPNp;
        public final /* synthetic */ GMtmhHQ vo5p9AUA;

        /* JADX INFO: renamed from: Fh.GMtmhHQ$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0045AAnYcst implements PbDateEntryView.MY3jR {
            public final /* synthetic */ UthFilter aXYSYCVY;
            public final /* synthetic */ PbDateEntryView eszJ2B0a;

            public C0045AAnYcst(PbDateEntryView pbDateEntryView, UthFilter uthFilter) {
                this.eszJ2B0a = pbDateEntryView;
                this.aXYSYCVY = uthFilter;
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0039  */
            @Override // net.one97.paytm.passbook.utility.PbDateEntryView.MY3jR
            public void eszJ2B0a(String str) {
                String str2;
                if (str != null && str.length() == 10) {
                    this.eszJ2B0a.getMBinding().zYD7SXW6.requestFocus();
                }
                PbDateEntryView pbDateEntryView = this.eszJ2B0a;
                if (str != null) {
                    String strSubstring = "DD/MM/YYYY".substring(str.length());
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    str2 = str + strSubstring;
                    if (str2 == null) {
                        str2 = "";
                    }
                } else {
                    str2 = "";
                }
                pbDateEntryView.setMDateHint(str2);
                DateRange dateRange = this.aXYSYCVY.getDateRange();
                if (dateRange == null) {
                    dateRange = new DateRange(null, null, null, null, 15, null);
                }
                dateRange.setEndDate(str);
                this.aXYSYCVY.setDateRange(dateRange);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements PbDateEntryView.MY3jR {
            public final /* synthetic */ UthFilter aXYSYCVY;
            public final /* synthetic */ PbDateEntryView eszJ2B0a;

            public MY3jR(PbDateEntryView pbDateEntryView, UthFilter uthFilter) {
                this.eszJ2B0a = pbDateEntryView;
                this.aXYSYCVY = uthFilter;
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0039  */
            @Override // net.one97.paytm.passbook.utility.PbDateEntryView.MY3jR
            public void eszJ2B0a(String str) {
                String str2;
                if (str != null && str.length() == 10) {
                    this.eszJ2B0a.getMBinding().zYD7SXW6.requestFocus();
                }
                PbDateEntryView pbDateEntryView = this.eszJ2B0a;
                if (str != null) {
                    String strSubstring = "DD/MM/YYYY".substring(str.length());
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    str2 = str + strSubstring;
                    if (str2 == null) {
                        str2 = "";
                    }
                } else {
                    str2 = "";
                }
                pbDateEntryView.setMDateHint(str2);
                DateRange dateRange = this.aXYSYCVY.getDateRange();
                if (dateRange == null) {
                    dateRange = new DateRange(null, null, null, null, 15, null);
                }
                dateRange.setStartDate(str);
                this.aXYSYCVY.setDateRange(dateRange);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(GMtmhHQ gMtmhHQ, p324kh.GU39Hcg binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = gMtmhHQ;
            this.njNibPNp = binding;
        }

        public static final Unit aNB31q(int i10) {
            return Unit.INSTANCE;
        }

        public static final void ceTXybVl(Ref.BooleanRef booleanRef, GMtmhHQ gMtmhHQ, p324kh.GU39Hcg gU39Hcg, XR9Xco xR9Xco, AAnYcst aAnYcst, CompoundButton view, boolean z10) {
            Intrinsics.checkNotNullParameter(view, "view");
            booleanRef.element = z10;
            AppCompatTextView tvFilterTitle = gU39Hcg.xnFvJEz;
            Intrinsics.checkNotNullExpressionValue(tvFilterTitle, "tvFilterTitle");
            gMtmhHQ.rJCQt16(z10, tvFilterTitle);
            if (z10 && Intrinsics.areEqual(xR9Xco.aXYSYCVY().getRequestParamValue(), "dateRange")) {
                aAnYcst.myMyVU(aAnYcst.njNibPNp, true);
            } else {
                aAnYcst.myMyVU(aAnYcst.njNibPNp, false);
            }
            H8UuVVi h8UuVVi = gMtmhHQ.vo5p9AUA;
            if (h8UuVVi == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listener");
                h8UuVVi = null;
            }
            h8UuVVi.bHQIPFRl(xR9Xco.aXYSYCVY());
        }

        public static final void d3penA(XR9Xco xR9Xco, p324kh.GU39Hcg gU39Hcg, GMtmhHQ gMtmhHQ, View view) {
            if (Intrinsics.areEqual(xR9Xco.eLbhX59K(), Boolean.TRUE)) {
                PaytmCheckBoxV3 paytmCheckBoxV3 = gU39Hcg.zYD7SXW6;
                paytmCheckBoxV3.setChecked(!paytmCheckBoxV3.isChecked());
                return;
            }
            RadioButton radioButton = gMtmhHQ.gmzPK;
            if (radioButton != null) {
                radioButton.setChecked(false);
            }
            if (!Intrinsics.areEqual(gMtmhHQ.gmzPK, gU39Hcg.i2VlO)) {
                PaytmRadioButtonV3 paytmRadioButtonV3 = gU39Hcg.i2VlO;
                paytmRadioButtonV3.setChecked(!paytmRadioButtonV3.isChecked());
            }
            gMtmhHQ.gmzPK = gU39Hcg.i2VlO.isChecked() ? gU39Hcg.i2VlO : null;
        }

        public static final void egsKh(Ref.BooleanRef booleanRef, GMtmhHQ gMtmhHQ, XR9Xco xR9Xco, p324kh.GU39Hcg gU39Hcg, CompoundButton view, boolean z10) {
            Intrinsics.checkNotNullParameter(view, "view");
            booleanRef.element = z10;
            H8UuVVi h8UuVVi = gMtmhHQ.vo5p9AUA;
            if (h8UuVVi == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listener");
                h8UuVVi = null;
            }
            h8UuVVi.bHQIPFRl(xR9Xco.aXYSYCVY());
            AppCompatTextView tvFilterTitle = gU39Hcg.xnFvJEz;
            Intrinsics.checkNotNullExpressionValue(tvFilterTitle, "tvFilterTitle");
            gMtmhHQ.rJCQt16(z10, tvFilterTitle);
        }

        public static final void fIz14cTt(PbDateEntryView pbDateEntryView, View view) {
            pbDateEntryView.eImdmIyv();
        }

        public static final Unit hOK23P5(int i10) {
            return Unit.INSTANCE;
        }

        public static final Unit m7KrVcu(String str) {
            Intrinsics.checkNotNullParameter(str, "<unused var>");
            return Unit.INSTANCE;
        }

        public static final Unit rrOpSI(PbDateEntryView pbDateEntryView, String it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if (it2.length() > 0) {
                AppCompatTextView appCompatTextView = pbDateEntryView.getMBinding().vo5p9AUA;
                if (appCompatTextView != null) {
                    net.one97.paytm.passbook.utility.NUIvmoc.bzHsCEa(appCompatTextView, true);
                }
                pbDateEntryView.getContext().getString(net.one97.paytm.passbook.Gyx10a.passbook_filter_start_date);
                pbDateEntryView.getMBinding().xINpNt2d.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(pbDateEntryView.getContext(), net.one97.paytm.passbook.SFMiYa.pass_bg_blue_border));
            } else {
                AppCompatTextView appCompatTextView2 = pbDateEntryView.getMBinding().vo5p9AUA;
                if (appCompatTextView2 != null) {
                    net.one97.paytm.passbook.utility.NUIvmoc.bzHsCEa(appCompatTextView2, false);
                }
                pbDateEntryView.getMBinding().xINpNt2d.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(pbDateEntryView.getContext(), net.one97.paytm.passbook.SFMiYa.gray_rounded_border_date));
            }
            return Unit.INSTANCE;
        }

        public static final void sVizei(PbDateEntryView pbDateEntryView, View view) {
            pbDateEntryView.eImdmIyv();
        }

        public static final Unit sgXstV(String str) {
            Intrinsics.checkNotNullParameter(str, "<unused var>");
            return Unit.INSTANCE;
        }

        public static final Unit ydGaB1bU(PbDateEntryView pbDateEntryView, String it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if (it2.length() > 0) {
                AppCompatTextView appCompatTextView = pbDateEntryView.getMBinding().vo5p9AUA;
                if (appCompatTextView != null) {
                    net.one97.paytm.passbook.utility.NUIvmoc.bzHsCEa(appCompatTextView, true);
                }
                pbDateEntryView.getContext().getString(net.one97.paytm.passbook.Gyx10a.passbook_filter_end_date);
                pbDateEntryView.getMBinding().xINpNt2d.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(pbDateEntryView.getContext(), net.one97.paytm.passbook.SFMiYa.pass_bg_blue_border));
            } else {
                AppCompatTextView appCompatTextView2 = pbDateEntryView.getMBinding().vo5p9AUA;
                if (appCompatTextView2 != null) {
                    net.one97.paytm.passbook.utility.NUIvmoc.bzHsCEa(appCompatTextView2, false);
                }
                pbDateEntryView.getMBinding().xINpNt2d.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(pbDateEntryView.getContext(), net.one97.paytm.passbook.SFMiYa.gray_rounded_border_date));
            }
            return Unit.INSTANCE;
        }

        public final CharSequence f4bPf() {
            Context context = this.njNibPNp.getRoot().getContext();
            String string = context.getString(net.one97.paytm.passbook.Gyx10a.pb_note);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = context.getString(net.one97.paytm.passbook.Gyx10a.pb_hidden_filter_note);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str = string + " " + string2;
            SpannableString spannableString = new SpannableString(str);
            Intrinsics.checkNotNull(context);
            spannableString.setSpan(new ForegroundColorSpan(net.one97.paytm.passbook.utility.UvR31Td.dUI84(context, net.one97.paytm.passbook.Bv3FS.textNoticeStrong)), 0, string.length(), 33);
            spannableString.setSpan(new ForegroundColorSpan(net.one97.paytm.passbook.utility.UvR31Td.dUI84(context, net.one97.paytm.passbook.Bv3FS.textNeutralStrong)), string.length() + 1, str.length(), 33);
            return spannableString;
        }

        /* JADX WARN: Code duplicated, block: B:21:0x009d  */
        /* JADX WARN: Code duplicated, block: B:24:0x00ae  */
        /* JADX WARN: Code duplicated, block: B:25:0x00b3  */
        /* JADX WARN: Code duplicated, block: B:35:0x00d6  */
        /* JADX WARN: Code duplicated, block: B:38:0x0135  */
        /* JADX WARN: Code duplicated, block: B:39:0x013a  */
        /* JADX WARN: Code duplicated, block: B:42:0x0141  */
        /* JADX WARN: Code duplicated, block: B:48:0x015c  */
        /* JADX WARN: Code duplicated, block: B:51:0x0175  */
        /* JADX WARN: Code duplicated, block: B:54:0x0186  */
        /* JADX WARN: Code duplicated, block: B:55:0x018b  */
        /* JADX WARN: Code duplicated, block: B:73:0x01d1  */
        public final void myMyVU(p324kh.GU39Hcg gU39Hcg, boolean z10) {
            DateRange dateRange;
            String startDateError;
            final PbDateEntryView pbDateEntryView;
            int i10;
            DateRange dateRange2;
            String endDate;
            DateRange dateRange3;
            String endDateError;
            DateRange dateRange4;
            String endDate2;
            if (!z10) {
                this.vo5p9AUA.uTIfLNK0().setDateRange(null);
                this.vo5p9AUA.uTIfLNK0().setDateRangeSelected(false);
                gU39Hcg.zigsCJW.oyaOvpOs();
                gU39Hcg.fdmP9GD.oyaOvpOs();
                Group groupDateRange = gU39Hcg.vskcqLTQ;
                Intrinsics.checkNotNullExpressionValue(groupDateRange, "groupDateRange");
                net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(groupDateRange);
                return;
            }
            UthFilter uthFilterUTIfLNK0 = this.vo5p9AUA.uTIfLNK0();
            if (uthFilterUTIfLNK0.getDateRange() == null) {
                uthFilterUTIfLNK0.setDateRange(new DateRange(null, null, null, null, 15, null));
            }
            final PbDateEntryView pbDateEntryView2 = gU39Hcg.zigsCJW;
            pbDateEntryView2.getMBinding().zYD7SXW6.setFocusable(false);
            pbDateEntryView2.getMBinding().zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: Fh.RNKsLmd
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GMtmhHQ.AAnYcst.sVizei(pbDateEntryView2, view);
                }
            });
            pbDateEntryView2.setMCalendarMinDate(uthFilterUTIfLNK0.getFromDateInEpochMillis());
            Context context = pbDateEntryView2.getContext();
            int i11 = net.one97.paytm.passbook.Gyx10a.passbook_filter_start_date;
            pbDateEntryView2.setMDateFloatingText(context.getString(i11));
            DateRange dateRange5 = uthFilterUTIfLNK0.getDateRange();
            String str = "";
            if (!TextUtils.isEmpty(dateRange5 != null ? dateRange5.getStartDate() : null)) {
                AppCompatTextView floatingHintTV = pbDateEntryView2.getMBinding().vo5p9AUA;
                Intrinsics.checkNotNullExpressionValue(floatingHintTV, "floatingHintTV");
                net.one97.paytm.passbook.utility.NUIvmoc.bzHsCEa(floatingHintTV, true);
                DateRange dateRange6 = uthFilterUTIfLNK0.getDateRange();
                if (dateRange6 == null || (startDate = dateRange6.getStartDate()) == null) {
                }
                pbDateEntryView2.setMDateText(startDate);
                if (pbDateEntryView2.getMDateText().length() == 0) {
                    pbDateEntryView2.setMDateHint(pbDateEntryView2.getContext().getString(i11));
                }
                dateRange = uthFilterUTIfLNK0.getDateRange();
                if (dateRange != null) {
                    startDateError = dateRange.getStartDateError();
                } else {
                    startDateError = null;
                }
                if (startDateError != null || startDateError.length() == 0) {
                    pbDateEntryView2.nyeBEo();
                } else {
                    DateRange dateRange7 = uthFilterUTIfLNK0.getDateRange();
                    pbDateEntryView2.rtsRj(dateRange7 != null ? dateRange7.getStartDateError() : null);
                    pbDateEntryView2.getMBinding().zYD7SXW6.requestFocus();
                }
                AppCompatEditText textInputEt = pbDateEntryView2.getMBinding().zYD7SXW6;
                Intrinsics.checkNotNullExpressionValue(textInputEt, "textInputEt");
                net.one97.paytm.passbook.utility.NUIvmoc.zDWsfFRp(textInputEt, 10L, new Function1() { // from class: Fh.I1KGSb0S
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GMtmhHQ.AAnYcst.m7KrVcu((String) obj);
                    }
                }, new Function1() { // from class: Fh.UjGBKKw
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GMtmhHQ.AAnYcst.rrOpSI(pbDateEntryView2, (String) obj);
                    }
                }, new Function1() { // from class: Fh.QChIE25g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GMtmhHQ.AAnYcst.hOK23P5(((Integer) obj).intValue());
                    }
                });
                pbDateEntryView2.c1pvtY(new MY3jR(pbDateEntryView2, uthFilterUTIfLNK0));
                pbDateEntryView = gU39Hcg.fdmP9GD;
                pbDateEntryView.getMBinding().zYD7SXW6.setFocusable(false);
                pbDateEntryView.getMBinding().zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: Fh.UvR31Td
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GMtmhHQ.AAnYcst.fIz14cTt(pbDateEntryView, view);
                    }
                });
                pbDateEntryView.setMCalendarMinDate(uthFilterUTIfLNK0.getFromDateInEpochMillis());
                Context context2 = pbDateEntryView.getContext();
                i10 = net.one97.paytm.passbook.Gyx10a.passbook_filter_end_date;
                pbDateEntryView.setMDateFloatingText(context2.getString(i10));
                dateRange2 = uthFilterUTIfLNK0.getDateRange();
                if (dateRange2 != null) {
                    endDate = dateRange2.getEndDate();
                } else {
                    endDate = null;
                }
                if (TextUtils.isEmpty(endDate)) {
                    AppCompatTextView floatingHintTV2 = pbDateEntryView.getMBinding().vo5p9AUA;
                    Intrinsics.checkNotNullExpressionValue(floatingHintTV2, "floatingHintTV");
                    net.one97.paytm.passbook.utility.NUIvmoc.bzHsCEa(floatingHintTV2, false);
                } else {
                    AppCompatTextView floatingHintTV3 = pbDateEntryView.getMBinding().vo5p9AUA;
                    Intrinsics.checkNotNullExpressionValue(floatingHintTV3, "floatingHintTV");
                    net.one97.paytm.passbook.utility.NUIvmoc.bzHsCEa(floatingHintTV3, true);
                    dateRange4 = uthFilterUTIfLNK0.getDateRange();
                    if (dateRange4 != null && (endDate2 = dateRange4.getEndDate()) != null) {
                        str = endDate2;
                    }
                }
                pbDateEntryView.setMDateText(str);
                if (pbDateEntryView.getMDateText().length() == 0) {
                    pbDateEntryView.setMDateHint(pbDateEntryView.getContext().getString(i10));
                }
                dateRange3 = uthFilterUTIfLNK0.getDateRange();
                if (dateRange3 != null) {
                    endDateError = dateRange3.getEndDateError();
                } else {
                    endDateError = null;
                }
                if (endDateError != null || endDateError.length() == 0) {
                    pbDateEntryView.nyeBEo();
                } else {
                    DateRange dateRange8 = uthFilterUTIfLNK0.getDateRange();
                    pbDateEntryView.rtsRj(dateRange8 != null ? dateRange8.getEndDateError() : null);
                    pbDateEntryView.getMBinding().zYD7SXW6.requestFocus();
                    DateRange dateRange9 = uthFilterUTIfLNK0.getDateRange();
                    String startDateError2 = dateRange9 != null ? dateRange9.getStartDateError() : null;
                    if (startDateError2 != null && startDateError2.length() != 0) {
                        gU39Hcg.zigsCJW.getMBinding().zYD7SXW6.requestFocus();
                        pbDateEntryView.jAM6dcNA();
                    }
                }
                AppCompatEditText textInputEt2 = pbDateEntryView.getMBinding().zYD7SXW6;
                Intrinsics.checkNotNullExpressionValue(textInputEt2, "textInputEt");
                net.one97.paytm.passbook.utility.NUIvmoc.zDWsfFRp(textInputEt2, 10L, new Function1() { // from class: Fh.O0DWnU
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GMtmhHQ.AAnYcst.sgXstV((String) obj);
                    }
                }, new Function1() { // from class: Fh.QLaNltKD
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GMtmhHQ.AAnYcst.ydGaB1bU(pbDateEntryView, (String) obj);
                    }
                }, new Function1() { // from class: Fh.EY5bX
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GMtmhHQ.AAnYcst.aNB31q(((Integer) obj).intValue());
                    }
                });
                pbDateEntryView.c1pvtY(new C0045AAnYcst(pbDateEntryView, uthFilterUTIfLNK0));
                Group groupDateRange2 = gU39Hcg.vskcqLTQ;
                Intrinsics.checkNotNullExpressionValue(groupDateRange2, "groupDateRange");
                net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(groupDateRange2, false, 1, null);
            }
            AppCompatTextView floatingHintTV4 = pbDateEntryView2.getMBinding().vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(floatingHintTV4, "floatingHintTV");
            net.one97.paytm.passbook.utility.NUIvmoc.bzHsCEa(floatingHintTV4, false);
            String startDate = "";
            pbDateEntryView2.setMDateText(startDate);
            if (pbDateEntryView2.getMDateText().length() == 0) {
                pbDateEntryView2.setMDateHint(pbDateEntryView2.getContext().getString(i11));
            }
            dateRange = uthFilterUTIfLNK0.getDateRange();
            if (dateRange != null) {
                startDateError = dateRange.getStartDateError();
            } else {
                startDateError = null;
            }
            if (startDateError != null) {
                pbDateEntryView2.nyeBEo();
            } else {
                pbDateEntryView2.nyeBEo();
            }
            AppCompatEditText textInputEt3 = pbDateEntryView2.getMBinding().zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(textInputEt3, "textInputEt");
            net.one97.paytm.passbook.utility.NUIvmoc.zDWsfFRp(textInputEt3, 10L, new Function1() { // from class: Fh.I1KGSb0S
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GMtmhHQ.AAnYcst.m7KrVcu((String) obj);
                }
            }, new Function1() { // from class: Fh.UjGBKKw
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GMtmhHQ.AAnYcst.rrOpSI(pbDateEntryView2, (String) obj);
                }
            }, new Function1() { // from class: Fh.QChIE25g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GMtmhHQ.AAnYcst.hOK23P5(((Integer) obj).intValue());
                }
            });
            pbDateEntryView2.c1pvtY(new MY3jR(pbDateEntryView2, uthFilterUTIfLNK0));
            pbDateEntryView = gU39Hcg.fdmP9GD;
            pbDateEntryView.getMBinding().zYD7SXW6.setFocusable(false);
            pbDateEntryView.getMBinding().zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: Fh.UvR31Td
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GMtmhHQ.AAnYcst.fIz14cTt(pbDateEntryView, view);
                }
            });
            pbDateEntryView.setMCalendarMinDate(uthFilterUTIfLNK0.getFromDateInEpochMillis());
            Context context3 = pbDateEntryView.getContext();
            i10 = net.one97.paytm.passbook.Gyx10a.passbook_filter_end_date;
            pbDateEntryView.setMDateFloatingText(context3.getString(i10));
            dateRange2 = uthFilterUTIfLNK0.getDateRange();
            if (dateRange2 != null) {
                endDate = dateRange2.getEndDate();
            } else {
                endDate = null;
            }
            if (TextUtils.isEmpty(endDate)) {
                AppCompatTextView floatingHintTV5 = pbDateEntryView.getMBinding().vo5p9AUA;
                Intrinsics.checkNotNullExpressionValue(floatingHintTV5, "floatingHintTV");
                net.one97.paytm.passbook.utility.NUIvmoc.bzHsCEa(floatingHintTV5, true);
                dateRange4 = uthFilterUTIfLNK0.getDateRange();
                if (dateRange4 != null) {
                    str = endDate2;
                }
            } else {
                AppCompatTextView floatingHintTV6 = pbDateEntryView.getMBinding().vo5p9AUA;
                Intrinsics.checkNotNullExpressionValue(floatingHintTV6, "floatingHintTV");
                net.one97.paytm.passbook.utility.NUIvmoc.bzHsCEa(floatingHintTV6, false);
            }
            pbDateEntryView.setMDateText(str);
            if (pbDateEntryView.getMDateText().length() == 0) {
                pbDateEntryView.setMDateHint(pbDateEntryView.getContext().getString(i10));
            }
            dateRange3 = uthFilterUTIfLNK0.getDateRange();
            if (dateRange3 != null) {
                endDateError = dateRange3.getEndDateError();
            } else {
                endDateError = null;
            }
            if (endDateError != null) {
                pbDateEntryView.nyeBEo();
            } else {
                pbDateEntryView.nyeBEo();
            }
            AppCompatEditText textInputEt4 = pbDateEntryView.getMBinding().zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(textInputEt4, "textInputEt");
            net.one97.paytm.passbook.utility.NUIvmoc.zDWsfFRp(textInputEt4, 10L, new Function1() { // from class: Fh.O0DWnU
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GMtmhHQ.AAnYcst.sgXstV((String) obj);
                }
            }, new Function1() { // from class: Fh.QLaNltKD
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GMtmhHQ.AAnYcst.ydGaB1bU(pbDateEntryView, (String) obj);
                }
            }, new Function1() { // from class: Fh.EY5bX
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GMtmhHQ.AAnYcst.aNB31q(((Integer) obj).intValue());
                }
            });
            pbDateEntryView.c1pvtY(new C0045AAnYcst(pbDateEntryView, uthFilterUTIfLNK0));
            Group groupDateRange3 = gU39Hcg.vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(groupDateRange3, "groupDateRange");
            net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(groupDateRange3, false, 1, null);
        }

        public final void z3luKc(final XR9Xco data, int i10) {
            Intrinsics.checkNotNullParameter(data, "data");
            if (Intrinsics.areEqual(data.eszJ2B0a(), "localHiddenFilter")) {
                MaterialCardView noteCard = this.njNibPNp.dNE3s;
                Intrinsics.checkNotNullExpressionValue(noteCard, "noteCard");
                net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(noteCard, false, 1, null);
                this.njNibPNp.bBHqyf.setText(f4bPf());
            } else {
                MaterialCardView noteCard2 = this.njNibPNp.dNE3s;
                Intrinsics.checkNotNullExpressionValue(noteCard2, "noteCard");
                net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(noteCard2);
            }
            if (i10 == this.vo5p9AUA.getCurrentList().size() - 1) {
                View divider = this.njNibPNp.xINpNt2d;
                Intrinsics.checkNotNullExpressionValue(divider, "divider");
                net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(divider);
            } else {
                View divider2 = this.njNibPNp.xINpNt2d;
                Intrinsics.checkNotNullExpressionValue(divider2, "divider");
                net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(divider2, false, 1, null);
            }
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            boolean selected = data.aXYSYCVY().getSelected();
            booleanRef.element = selected;
            final p324kh.GU39Hcg gU39Hcg = this.njNibPNp;
            final GMtmhHQ gMtmhHQ = this.vo5p9AUA;
            gU39Hcg.zYD7SXW6.setChecked(selected);
            this.njNibPNp.i2VlO.setChecked(booleanRef.element);
            if (Intrinsics.areEqual(data.eLbhX59K(), Boolean.TRUE)) {
                PaytmCheckBoxV3 checkbox = gU39Hcg.zYD7SXW6;
                Intrinsics.checkNotNullExpressionValue(checkbox, "checkbox");
                net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(checkbox, false, 1, null);
                PaytmRadioButtonV3 radioButton = gU39Hcg.i2VlO;
                Intrinsics.checkNotNullExpressionValue(radioButton, "radioButton");
                net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(radioButton);
            } else {
                PaytmRadioButtonV3 radioButton2 = gU39Hcg.i2VlO;
                Intrinsics.checkNotNullExpressionValue(radioButton2, "radioButton");
                net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(radioButton2, false, 1, null);
                PaytmCheckBoxV3 checkbox2 = gU39Hcg.zYD7SXW6;
                Intrinsics.checkNotNullExpressionValue(checkbox2, "checkbox");
                net.one97.paytm.passbook.utility.NUIvmoc.rtsRj(checkbox2);
            }
            String logoUrl = data.aXYSYCVY().getLogoUrl();
            if (logoUrl == null || logoUrl.length() == 0) {
                AppCompatImageView ivBankIcon = gU39Hcg.pz7TsV;
                Intrinsics.checkNotNullExpressionValue(ivBankIcon, "ivBankIcon");
                net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(ivBankIcon);
                View borderView = gU39Hcg.gmzPK;
                Intrinsics.checkNotNullExpressionValue(borderView, "borderView");
                net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(borderView);
            } else {
                AppCompatImageView ivBankIcon2 = gU39Hcg.pz7TsV;
                Intrinsics.checkNotNullExpressionValue(ivBankIcon2, "ivBankIcon");
                net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(ivBankIcon2, false, 1, null);
                View borderView2 = gU39Hcg.gmzPK;
                Intrinsics.checkNotNullExpressionValue(borderView2, "borderView");
                net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(borderView2, false, 1, null);
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context = this.njNibPNp.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), logoUrl, null, 2, null);
                int i11 = net.one97.paytm.passbook.VVpVRy.dimen_14dp;
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.nZaGFW(i11, i11), gU39Hcg.pz7TsV, null, 2, null);
            }
            gU39Hcg.xnFvJEz.setText(data.aXYSYCVY().getDisplayName());
            gU39Hcg.zYD7SXW6.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: Fh.ZKBAd
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    GMtmhHQ.AAnYcst.egsKh(booleanRef, gMtmhHQ, data, gU39Hcg, compoundButton, z10);
                }
            });
            boolean z10 = booleanRef.element;
            AppCompatTextView tvFilterTitle = gU39Hcg.xnFvJEz;
            Intrinsics.checkNotNullExpressionValue(tvFilterTitle, "tvFilterTitle");
            gMtmhHQ.rJCQt16(z10, tvFilterTitle);
            if (booleanRef.element) {
                gMtmhHQ.gmzPK = gU39Hcg.i2VlO;
                if (Intrinsics.areEqual(data.aXYSYCVY().getRequestParamValue(), "dateRange")) {
                    myMyVU(this.njNibPNp, true);
                } else {
                    myMyVU(this.njNibPNp, false);
                }
            }
            gU39Hcg.i2VlO.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: Fh.Qq2TyU2J
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    GMtmhHQ.AAnYcst.ceTXybVl(booleanRef, gMtmhHQ, gU39Hcg, data, this, compoundButton, z11);
                }
            });
            gU39Hcg.getRoot().setOnClickListener(new View.OnClickListener() { // from class: Fh.AfGFIA
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GMtmhHQ.AAnYcst.d3penA(data, gU39Hcg, gMtmhHQ, view);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GMtmhHQ(UthFilter uthFilter) {
        super(new YcaGN());
        Intrinsics.checkNotNullParameter(uthFilter, "uthFilter");
        this.njNibPNp = uthFilter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rJCQt16(boolean z10, AppCompatTextView appCompatTextView) {
        Context context = appCompatTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        appCompatTextView.setTextAppearance(net.one97.paytm.passbook.utility.UvR31Td.rjljd6i(context, z10 ? net.one97.paytm.passbook.Bv3FS.paytmTextAppearanceBodyBold : net.one97.paytm.passbook.Bv3FS.paytmTextAppearanceBody));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        String strEszJ2B0a = ((XR9Xco) getItem(i10)).eszJ2B0a();
        if (strEszJ2B0a == null) {
            return 1;
        }
        int iHashCode = strEszJ2B0a.hashCode();
        if (iHashCode == -1251333115) {
            return strEszJ2B0a.equals("accountFilter") ? 0 : 1;
        }
        if (iHashCode != -1223462971) {
            return (iHashCode == 3076014 && strEszJ2B0a.equals("date")) ? 3 : 1;
        }
        return !strEszJ2B0a.equals("amountRange") ? 1 : 4;
    }

    public final void mTWLV(H8UuVVi listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.vo5p9AUA = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof AAnYcst) {
            Object item = getItem(i10);
            Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
            ((AAnYcst) holder).z3luKc((XR9Xco) item, i10);
        } else if (holder instanceof Jg4Z0Io9) {
            ((Jg4Z0Io9) holder).fk0tr(this.njNibPNp);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 != 4) {
            p324kh.GU39Hcg gU39HcgELbhX59K = p324kh.GU39Hcg.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(gU39HcgELbhX59K, "inflate(...)");
            return new AAnYcst(this, gU39HcgELbhX59K);
        }
        p324kh.W7Cnq5 w7Cnq5ELbhX59K = p324kh.W7Cnq5.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(w7Cnq5ELbhX59K, "inflate(...)");
        H8UuVVi h8UuVVi = this.vo5p9AUA;
        if (h8UuVVi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            h8UuVVi = null;
        }
        return new Jg4Z0Io9(w7Cnq5ELbhX59K, h8UuVVi);
    }

    public final UthFilter uTIfLNK0() {
        return this.njNibPNp;
    }
}
