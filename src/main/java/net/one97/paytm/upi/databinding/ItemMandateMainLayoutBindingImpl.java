package net.one97.paytm.upi.databinding;

import Io.MandateItem;
import Io.MandatePayee;
import Io.MandatePayer;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.onboarding.profile.UpiProfileImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class ItemMandateMainLayoutBindingImpl extends ItemMandateMainLayoutBinding implements Un.MY3jR.InterfaceC0201MY3jR {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback18;
    private final View.OnClickListener mCallback19;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.merchantImageView, 21);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.lineOne, 22);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.lineTwo, 23);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.availableBalanceTextView, 24);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.checkBalanceLoader, 25);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.lineThree, 26);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.loader, 27);
        sparseIntArray.put(net.one97.paytm.upi.Bv3FS.recyclerViewTimeline, 28);
    }

    public ItemMandateMainLayoutBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 29, sIncludes, sViewsWithIds));
    }

    @Override // Un.MY3jR.InterfaceC0201MY3jR
    public final void _internalCallbackOnClick(int i10, View view) {
        if (i10 == 1) {
            MandateItem mandateItem = this.mModel;
            Lo.MY3jR mY3jR = this.mListener;
            if (mY3jR == null || mandateItem == null) {
                return;
            }
            String umn = mandateItem.getUmn();
            if (mandateItem.checkIsIpoTxn()) {
                mY3jR.ygu2r(umn, this.copyUMNTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_ipo_umn_no_copied));
                return;
            } else {
                mY3jR.ygu2r(umn, this.copyUMNTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_automatic_umn_no_copied));
                return;
            }
        }
        if (i10 != 2) {
            return;
        }
        MandateItem mandateItem2 = this.mModel;
        Lo.MY3jR mY3jR2 = this.mListener;
        if (mY3jR2 == null || mandateItem2 == null) {
            return;
        }
        String rrn = mandateItem2.getRrn();
        if (mandateItem2.checkIsIpoTxn()) {
            mY3jR2.ygu2r(rrn, this.rrnCopyTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_ipo_ref_no_copied));
        } else {
            mY3jR2.ygu2r(rrn, this.rrnCopyTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_automatic_ref_no_copied));
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:101:0x0300  */
    /* JADX WARN: Code duplicated, block: B:104:0x030e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0310  */
    /* JADX WARN: Code duplicated, block: B:106:0x0315  */
    /* JADX WARN: Code duplicated, block: B:109:0x031f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0334  */
    /* JADX WARN: Code duplicated, block: B:113:0x0342  */
    /* JADX WARN: Code duplicated, block: B:114:0x0355  */
    /* JADX WARN: Code duplicated, block: B:115:0x0359  */
    /* JADX WARN: Code duplicated, block: B:118:0x0364 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0366  */
    /* JADX WARN: Code duplicated, block: B:121:0x036a  */
    /* JADX WARN: Code duplicated, block: B:124:0x036f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0374  */
    /* JADX WARN: Code duplicated, block: B:129:0x0381  */
    /* JADX WARN: Code duplicated, block: B:131:0x038a  */
    /* JADX WARN: Code duplicated, block: B:134:0x0404  */
    /* JADX WARN: Code duplicated, block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0254 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0256  */
    /* JADX WARN: Code duplicated, block: B:78:0x025b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0268  */
    /* JADX WARN: Code duplicated, block: B:82:0x027f  */
    /* JADX WARN: Code duplicated, block: B:85:0x028e  */
    /* JADX WARN: Code duplicated, block: B:86:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:87:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:90:0x02b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:92:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:95:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:96:0x02db  */
    /* JADX WARN: Code duplicated, block: B:99:0x02e9  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        String string;
        String str;
        String str2;
        String string2;
        String string3;
        String string4;
        String str3;
        String str4;
        String bankIfsc;
        String strZDWsfFRp;
        String strConcat;
        String strDUI84;
        String string5;
        String strD3penA;
        String str5;
        MandatePayee mandatePayee;
        String string6;
        String string7;
        String string8;
        String string9;
        String str6;
        String string10;
        String str7;
        String string11;
        String str8;
        long j13;
        String str9;
        String str10;
        String str11;
        String str12;
        String rrn;
        String str13;
        String string12;
        String umn;
        String str14;
        String string13;
        String amount;
        String strAXYSYCVY;
        String str15;
        String string14;
        String recurrence;
        MandatePayer mandatePayer;
        String transactionalAmount;
        String bankAccount;
        String bankName;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        MandateItem mandateItem = this.mModel;
        long j14 = j10 & 6;
        boolean z10 = false;
        if (j14 != 0) {
            if (mandateItem != null) {
                String impInfo = mandateItem.getImpInfo();
                MandatePayer payer = mandateItem.getPayer();
                String state = mandateItem.getState();
                MandatePayee payee = mandateItem.getPayee();
                boolean zCheckIsIpoTxn = mandateItem.checkIsIpoTxn();
                transactionalAmount = mandateItem.getTransactionalAmount();
                recurrence = mandateItem.getRecurrence();
                j11 = 0;
                str4 = impInfo;
                z10 = zCheckIsIpoTxn;
                mandatePayee = payee;
                str5 = state;
                mandatePayer = payer;
            } else {
                j11 = 0;
                recurrence = null;
                str4 = null;
                mandatePayer = null;
                str5 = null;
                mandatePayee = null;
                transactionalAmount = null;
            }
            if (j14 != 0) {
                j10 |= z10 ? 357913936L : 178956968L;
            }
            if (mandatePayer != null) {
                bankAccount = mandatePayer.getBankAccount();
                bankName = mandatePayer.getBankName();
                bankIfsc = mandatePayer.getBankIfsc();
            } else {
                bankAccount = null;
                bankName = null;
                bankIfsc = null;
            }
            String userName = mandatePayee != null ? mandatePayee.getUserName() : null;
            string6 = this.viewHistoryTextView.getResources().getString(z10 ? net.one97.paytm.upi.Gyx10a.mt_ipo_view_history : net.one97.paytm.upi.Gyx10a.mt_automatic_view_history);
            string5 = this.amountTitleTextView.getResources().getString(z10 ? net.one97.paytm.upi.Gyx10a.mt_ipo_bid_amount : net.one97.paytm.upi.Gyx10a.mt_automatic_mandate_amount);
            String string15 = z10 ? this.checkBalanceTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_ipo_check_balance) : this.checkBalanceTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_automatic_check_balance);
            string2 = z10 ? this.copyUMNTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_ipo_copy) : this.copyUMNTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_automatic_copy);
            string4 = z10 ? this.frequencyTitleTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_ipo_frequency) : this.frequencyTitleTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_automatic_frequency);
            String string16 = z10 ? this.moneyPaidTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_ipo_money_blocked_in) : this.moneyPaidTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_automatic_money_will_be_played_from);
            string = z10 ? this.automaticTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_ipo_payment_for) : this.automaticTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_automatic_payment_for);
            String string17 = z10 ? this.importantTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_ipo_important) : this.importantTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_automatic_important);
            string3 = z10 ? this.rrnCopyTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_ipo_copy) : this.rrnCopyTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_automatic_copy);
            String strZPJpxWz = net.one97.paytm.pluginupi.common.utils.VVpVRy.zPJpxWz(transactionalAmount);
            strZDWsfFRp = Oo.MY3jR.zDWsfFRp(getRoot().getContext(), recurrence, z10);
            String strEImdmIyv = ZTkvew3.eImdmIyv(bankAccount);
            strDUI84 = net.one97.paytm.pluginupi.common.utils.ZKBAd.dUI84(userName);
            strD3penA = ExtensionsKt.d3penA(strZPJpxWz);
            if (bankName != null) {
                str3 = string16;
                strConcat = bankName.concat(strEImdmIyv);
            } else {
                str3 = string16;
                strConcat = null;
            }
            long j15 = j10;
            str = string15;
            j12 = j15;
            str2 = string17;
        } else {
            mandateItem = mandateItem;
            j11 = 0;
            j12 = j10;
            z10 = false;
            string = null;
            str = null;
            str2 = null;
            string2 = null;
            string3 = null;
            string4 = null;
            str3 = null;
            str4 = null;
            bankIfsc = null;
            strZDWsfFRp = null;
            strConcat = null;
            strDUI84 = null;
            string5 = null;
            strD3penA = null;
            str5 = null;
            mandatePayee = null;
            string6 = null;
        }
        if ((j12 & 24576) != j11) {
            String vpa = mandatePayee != null ? mandatePayee.getVpa() : null;
            string7 = (j12 & 8192) != j11 ? this.subHeadingTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_automatic_upi_id, vpa) : null;
            if ((j12 & 16384) != j11) {
                string8 = this.subHeadingTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_ipo_upi_id, vpa);
                string7 = string7;
            }
            if ((j12 & 6144) != j11) {
                if (mandateItem != null) {
                    amount = mandateItem.getAmount();
                } else {
                    amount = null;
                }
                strAXYSYCVY = net.one97.paytm.upi.common.util.AAnYcst.aXYSYCVY(amount);
                if ((j12 & 4096) != j11) {
                    str15 = strAXYSYCVY;
                    string14 = this.amountInWordsTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_ipo_upto, str15);
                } else {
                    str15 = strAXYSYCVY;
                    string14 = null;
                }
                if ((j12 & 2048) != j11) {
                    str6 = string14;
                    string9 = this.amountInWordsTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_automatic_upto, str15);
                } else {
                    str6 = string14;
                    string9 = null;
                }
            } else {
                string7 = string7;
                string8 = string8;
                string9 = null;
                str6 = null;
            }
            if ((j12 & 402653184) != j11) {
                if (mandateItem != null) {
                    umn = mandateItem.getUmn();
                } else {
                    umn = null;
                }
                if ((j12 & 268435456) != j11) {
                    str14 = umn;
                    string13 = this.umnpTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_ipo_umn_no, str14);
                } else {
                    str14 = umn;
                    string13 = null;
                }
                if ((j12 & 134217728) != j11) {
                    str7 = string13;
                    string10 = this.umnpTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_automatic_umn_no, str14);
                } else {
                    str7 = string13;
                    string10 = null;
                }
            } else {
                string9 = string9;
                string10 = null;
                str7 = null;
            }
            if ((j12 & 1572864) != j11) {
                if (mandateItem != null) {
                    rrn = mandateItem.getRrn();
                } else {
                    rrn = null;
                }
                if ((j12 & 1048576) != j11) {
                    str13 = rrn;
                    string12 = this.rrnTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_ipo_upi_ref_no, str13);
                } else {
                    str13 = rrn;
                    string12 = null;
                }
                if ((j12 & 524288) != j11) {
                    str8 = string12;
                    string11 = this.rrnTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_automatic_upi_ref_no, str13);
                } else {
                    str8 = string12;
                    string11 = null;
                }
            } else {
                string10 = string10;
                string11 = null;
                str8 = null;
            }
            j13 = j12 & 6;
            if (j13 != j11) {
                if (z10) {
                    string9 = str6;
                }
                if (z10) {
                    string7 = string8;
                }
                if (!z10) {
                    str8 = string11;
                }
                if (!z10) {
                    str7 = string10;
                }
                str10 = string7;
                str9 = string9;
                str12 = str7;
                str11 = str8;
            } else {
                str9 = null;
                str10 = null;
                str11 = null;
                str12 = null;
            }
            if (j13 != j11) {
                cozkde5.XbU7b.osx7Pl0E(this.accountTextView, strConcat);
                cozkde5.XbU7b.osx7Pl0E(this.amountInWordsTextView, str9);
                cozkde5.XbU7b.osx7Pl0E(this.amountTextView, strD3penA);
                cozkde5.XbU7b.osx7Pl0E(this.amountTitleTextView, string5);
                cozkde5.XbU7b.osx7Pl0E(this.automaticTextView, string);
                net.one97.paytm.upi.common.util.N1vNRFSd.dUI84(this.bankImageView, bankIfsc);
                cozkde5.XbU7b.osx7Pl0E(this.checkBalanceTextView, str);
                cozkde5.XbU7b.osx7Pl0E(this.copyUMNTextView, string2);
                cozkde5.XbU7b.osx7Pl0E(this.frequencyTextView, strZDWsfFRp);
                cozkde5.XbU7b.osx7Pl0E(this.frequencyTitleTextView, string4);
                cozkde5.XbU7b.osx7Pl0E(this.headingTextView, strDUI84);
                cozkde5.XbU7b.osx7Pl0E(this.importantMessageTextView, str4);
                cozkde5.XbU7b.osx7Pl0E(this.importantTextView, str2);
                cozkde5.XbU7b.osx7Pl0E(this.moneyPaidTextView, str3);
                cozkde5.XbU7b.osx7Pl0E(this.rrnCopyTextView, string3);
                cozkde5.XbU7b.osx7Pl0E(this.rrnTextView, str11);
                net.one97.paytm.upi.common.util.RFQ3AA8.eszJ2B0a(this.statusImageView, str5);
                cozkde5.XbU7b.osx7Pl0E(this.subHeadingTextView, str10);
                cozkde5.XbU7b.osx7Pl0E(this.umnpTextView, str12);
                cozkde5.XbU7b.osx7Pl0E(this.viewHistoryTextView, string6);
            }
            if ((j12 & 4) != j11) {
                this.copyUMNTextView.setOnClickListener(this.mCallback18);
                this.rrnCopyTextView.setOnClickListener(this.mCallback19);
            }
        }
        string3 = string3;
        str3 = str3;
        str5 = str5;
        string7 = null;
        string8 = null;
        if ((j12 & 6144) != j11) {
            if (mandateItem != null) {
                amount = mandateItem.getAmount();
            } else {
                amount = null;
            }
            strAXYSYCVY = net.one97.paytm.upi.common.util.AAnYcst.aXYSYCVY(amount);
            if ((j12 & 4096) != j11) {
                str15 = strAXYSYCVY;
                string14 = this.amountInWordsTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_ipo_upto, str15);
            } else {
                str15 = strAXYSYCVY;
                string14 = null;
            }
            if ((j12 & 2048) != j11) {
                str6 = string14;
                string9 = this.amountInWordsTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_automatic_upto, str15);
            } else {
                str6 = string14;
                string9 = null;
            }
        } else {
            string7 = string7;
            string8 = string8;
            string9 = null;
            str6 = null;
        }
        if ((j12 & 402653184) != j11) {
            if (mandateItem != null) {
                umn = mandateItem.getUmn();
            } else {
                umn = null;
            }
            if ((j12 & 268435456) != j11) {
                str14 = umn;
                string13 = this.umnpTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_ipo_umn_no, str14);
            } else {
                str14 = umn;
                string13 = null;
            }
            if ((j12 & 134217728) != j11) {
                str7 = string13;
                string10 = this.umnpTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_automatic_umn_no, str14);
            } else {
                str7 = string13;
                string10 = null;
            }
        } else {
            string9 = string9;
            string10 = null;
            str7 = null;
        }
        if ((j12 & 1572864) != j11) {
            if (mandateItem != null) {
                rrn = mandateItem.getRrn();
            } else {
                rrn = null;
            }
            if ((j12 & 1048576) != j11) {
                str13 = rrn;
                string12 = this.rrnTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_ipo_upi_ref_no, str13);
            } else {
                str13 = rrn;
                string12 = null;
            }
            if ((j12 & 524288) != j11) {
                str8 = string12;
                string11 = this.rrnTextView.getResources().getString(net.one97.paytm.upi.Gyx10a.mt_automatic_upi_ref_no, str13);
            } else {
                str8 = string12;
                string11 = null;
            }
        } else {
            string10 = string10;
            string11 = null;
            str8 = null;
        }
        j13 = j12 & 6;
        if (j13 != j11) {
            if (z10) {
                string9 = str6;
            }
            if (z10) {
                string7 = string8;
            }
            if (!z10) {
                str8 = string11;
            }
            if (!z10) {
                str7 = string10;
            }
            str10 = string7;
            str9 = string9;
            str12 = str7;
            str11 = str8;
        } else {
            str9 = null;
            str10 = null;
            str11 = null;
            str12 = null;
        }
        if (j13 != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.accountTextView, strConcat);
            cozkde5.XbU7b.osx7Pl0E(this.amountInWordsTextView, str9);
            cozkde5.XbU7b.osx7Pl0E(this.amountTextView, strD3penA);
            cozkde5.XbU7b.osx7Pl0E(this.amountTitleTextView, string5);
            cozkde5.XbU7b.osx7Pl0E(this.automaticTextView, string);
            net.one97.paytm.upi.common.util.N1vNRFSd.dUI84(this.bankImageView, bankIfsc);
            cozkde5.XbU7b.osx7Pl0E(this.checkBalanceTextView, str);
            cozkde5.XbU7b.osx7Pl0E(this.copyUMNTextView, string2);
            cozkde5.XbU7b.osx7Pl0E(this.frequencyTextView, strZDWsfFRp);
            cozkde5.XbU7b.osx7Pl0E(this.frequencyTitleTextView, string4);
            cozkde5.XbU7b.osx7Pl0E(this.headingTextView, strDUI84);
            cozkde5.XbU7b.osx7Pl0E(this.importantMessageTextView, str4);
            cozkde5.XbU7b.osx7Pl0E(this.importantTextView, str2);
            cozkde5.XbU7b.osx7Pl0E(this.moneyPaidTextView, str3);
            cozkde5.XbU7b.osx7Pl0E(this.rrnCopyTextView, string3);
            cozkde5.XbU7b.osx7Pl0E(this.rrnTextView, str11);
            net.one97.paytm.upi.common.util.RFQ3AA8.eszJ2B0a(this.statusImageView, str5);
            cozkde5.XbU7b.osx7Pl0E(this.subHeadingTextView, str10);
            cozkde5.XbU7b.osx7Pl0E(this.umnpTextView, str12);
            cozkde5.XbU7b.osx7Pl0E(this.viewHistoryTextView, string6);
        }
        if ((j12 & 4) != j11) {
            this.copyUMNTextView.setOnClickListener(this.mCallback18);
            this.rrnCopyTextView.setOnClickListener(this.mCallback19);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.mDirtyFlags != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // net.one97.paytm.upi.databinding.ItemMandateMainLayoutBinding
    public void setListener(Lo.MY3jR mY3jR) {
        this.mListener = mY3jR;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.ivfTYNl);
        super.requestRebind();
    }

    @Override // net.one97.paytm.upi.databinding.ItemMandateMainLayoutBinding
    public void setModel(MandateItem mandateItem) {
        this.mModel = mandateItem;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(net.one97.paytm.upi.AAnYcst.dUI84);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (net.one97.paytm.upi.AAnYcst.ivfTYNl == i10) {
            setListener((Lo.MY3jR) obj);
            return true;
        }
        if (net.one97.paytm.upi.AAnYcst.dUI84 != i10) {
            return false;
        }
        setModel((MandateItem) obj);
        return true;
    }

    private ItemMandateMainLayoutBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (TextView) objArr[9], (TextView) objArr[7], (TextView) objArr[5], (TextView) objArr[4], (TextView) objArr[1], (TextView) objArr[24], (ImageView) objArr[11], (LottieAnimationView) objArr[25], (TextView) objArr[10], (TextView) objArr[17], (TextView) objArr[13], (TextView) objArr[12], (TextView) objArr[2], (TextView) objArr[15], (TextView) objArr[14], (View) objArr[22], (View) objArr[26], (View) objArr[23], (LottieAnimationView) objArr[27], (UpiProfileImageView) objArr[21], (TextView) objArr[8], (RecyclerView) objArr[28], (TextView) objArr[19], (TextView) objArr[18], (ImageView) objArr[6], (TextView) objArr[3], (TextView) objArr[16], (TextView) objArr[20]);
        this.mDirtyFlags = -1L;
        this.accountTextView.setTag(null);
        this.amountInWordsTextView.setTag(null);
        this.amountTextView.setTag(null);
        this.amountTitleTextView.setTag(null);
        this.automaticTextView.setTag(null);
        this.bankImageView.setTag(null);
        this.checkBalanceTextView.setTag(null);
        this.copyUMNTextView.setTag(null);
        this.frequencyTextView.setTag(null);
        this.frequencyTitleTextView.setTag(null);
        this.headingTextView.setTag(null);
        this.importantMessageTextView.setTag(null);
        this.importantTextView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.moneyPaidTextView.setTag(null);
        this.rrnCopyTextView.setTag(null);
        this.rrnTextView.setTag(null);
        this.statusImageView.setTag(null);
        this.subHeadingTextView.setTag(null);
        this.umnpTextView.setTag(null);
        this.viewHistoryTextView.setTag(null);
        setRootTag(view);
        this.mCallback19 = new Un.MY3jR(this, 2);
        this.mCallback18 = new Un.MY3jR(this, 1);
        invalidateAll();
    }
}
