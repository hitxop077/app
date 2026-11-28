package com.paytm.android.pd.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Space;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.RkdvoZ;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.paytm.android.ebd.ui.EBDTextInputEditText;
import com.paytm.android.ebd.ui.EBDTextInputLayout;
import com.paytm.android.ebd.view.Ctz0A;
import com.paytm.android.ebd.viewmodel.EBDViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class EbdLayoutBindingImpl extends EbdLayoutBinding implements V3.MY3jR.InterfaceC0208MY3jR {
    private static final androidx.databinding.VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback1;
    private final View.OnClickListener mCallback2;
    private final View.OnClickListener mCallback3;
    private final View.OnClickListener mCallback4;
    private final View.OnClickListener mCallback5;
    private final View.OnClickListener mCallback6;
    private long mDirtyFlags;
    private final EBDTextInputEditText mboundView12;
    private final FrameLayout mboundView17;
    private final EBDTextInputEditText mboundView4;
    private final EBDTextInputEditText mboundView6;

    static {
        androidx.databinding.VI3TfJlk.HicDZW hicDZW = new androidx.databinding.VI3TfJlk.HicDZW(32);
        sIncludes = hicDZW;
        hicDZW.eszJ2B0a(2, new String[]{"layout_ebd_copied_text", "ebd_shimmer_layout", "layout_ebd_get_copied_text", "proceed_button_layout"}, new int[]{20, 21, 22, 23}, new int[]{p760z3.VVpVRy.layout_ebd_copied_text, p760z3.VVpVRy.ebd_shimmer_layout, p760z3.VVpVRy.layout_ebd_get_copied_text, p760z3.VVpVRy.proceed_button_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(p760z3.Bv3FS.logo_container, 19);
        sparseIntArray.put(p760z3.Bv3FS.toolbarRootContainer, 24);
        sparseIntArray.put(p760z3.Bv3FS.iv_back_button, 25);
        sparseIntArray.put(p760z3.Bv3FS.nsvParent, 26);
        sparseIntArray.put(p760z3.Bv3FS.toolbarContainer, 27);
        sparseIntArray.put(p760z3.Bv3FS.collapsing_toolbar, 28);
        sparseIntArray.put(p760z3.Bv3FS.barrierCopySection, 29);
        sparseIntArray.put(p760z3.Bv3FS.spaceInScrollView, 30);
        sparseIntArray.put(p760z3.Bv3FS.spaceLogo, 31);
    }

    public EbdLayoutBindingImpl(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 32, sIncludes, sViewsWithIds));
    }

    private boolean onChangeFragmentAllowKeyboardOpen(AfGFIA afGFIA, int i10) {
        if (i10 != p760z3.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        return true;
    }

    private boolean onChangeGetCopiedTextTop(LayoutEbdGetCopiedTextBinding layoutEbdGetCopiedTextBinding, int i10) {
        if (i10 != p760z3.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeProceedButtonTop(ProceedButtonLayoutBinding proceedButtonLayoutBinding, int i10) {
        if (i10 != p760z3.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    private boolean onChangeShimmerMtEbdLayout(EbdShimmerLayoutBinding ebdShimmerLayoutBinding, int i10) {
        if (i10 != p760z3.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeTvCopiedText(LayoutEbdCopiedTextBinding layoutEbdCopiedTextBinding, int i10) {
        if (i10 != p760z3.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16384;
        }
        return true;
    }

    private boolean onChangeViewModelAccountNumberLiveData(AfGFIA afGFIA, int i10) {
        if (i10 != p760z3.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeViewModelBankNameLiveData(AfGFIA afGFIA, int i10) {
        if (i10 != p760z3.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8192;
        }
        return true;
    }

    private boolean onChangeViewModelIfscLiveData(AfGFIA afGFIA, int i10) {
        if (i10 != p760z3.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 512;
        }
        return true;
    }

    private boolean onChangeViewModelReceiverNameLiveData(AfGFIA afGFIA, int i10) {
        if (i10 != p760z3.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        return true;
    }

    private boolean onChangeViewModelShowBankNameAndOptions(AfGFIA afGFIA, int i10) {
        if (i10 != p760z3.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2048;
        }
        return true;
    }

    private boolean onChangeViewModelShowCopiedTextBox(AfGFIA afGFIA, int i10) {
        if (i10 != p760z3.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeViewModelShowCopyPasteBanner(AfGFIA afGFIA, int i10) {
        if (i10 != p760z3.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1024;
        }
        return true;
    }

    private boolean onChangeViewModelShowFindIfscBtn(AfGFIA afGFIA, int i10) {
        if (i10 != p760z3.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4096;
        }
        return true;
    }

    private boolean onChangeViewModelShowFindIfscGtm(AfGFIA afGFIA, int i10) {
        if (i10 != p760z3.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    private boolean onChangeViewModelShowShimmerView(AfGFIA afGFIA, int i10) {
        if (i10 != p760z3.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        return true;
    }

    @Override // V3.MY3jR.InterfaceC0208MY3jR
    public final void _internalCallbackOnClick(int i10, View view) {
        switch (i10) {
            case 1:
                Ctz0A ctz0A = this.mFragment;
                if (ctz0A != null) {
                    ctz0A.zMO5wV();
                }
                break;
            case 2:
                Ctz0A ctz0A2 = this.mFragment;
                if (ctz0A2 != null) {
                    ctz0A2.zMO5wV();
                }
                break;
            case 3:
                Ctz0A ctz0A3 = this.mFragment;
                if (ctz0A3 != null) {
                    ctz0A3.gkH7cc5();
                }
                break;
            case 4:
                Ctz0A ctz0A4 = this.mFragment;
                if (ctz0A4 != null) {
                    ctz0A4.gkH7cc5();
                }
                break;
            case 5:
                Ctz0A ctz0A5 = this.mFragment;
                if (ctz0A5 != null) {
                    ctz0A5.gkH7cc5();
                }
                break;
            case 6:
                Ctz0A ctz0A6 = this.mFragment;
                if (ctz0A6 != null) {
                    ctz0A6.gkH7cc5();
                }
                break;
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        boolean zSafeUnbox;
        long j11;
        long j12;
        long j13;
        long j14;
        boolean zOZ7qYn;
        String strEszJ2B0a;
        boolean z10;
        String strZDWsfFRp;
        boolean zDUI84;
        CharSequence charSequenceAXYSYCVY;
        boolean zSafeUnbox2;
        String strZDWsfFRp2;
        boolean zOsx7Pl0E;
        boolean z11;
        String strEszJ2B0a2;
        boolean z12;
        boolean zSafeUnbox3;
        boolean z13;
        CharSequence charSequence;
        String str;
        boolean zSafeUnbox4;
        boolean zSafeUnbox5;
        boolean zOZ7qYn2;
        String strZDWsfFRp3;
        boolean zSafeUnbox6;
        boolean z14;
        CharSequence charSequenceAXYSYCVY2;
        String strEszJ2B0a3;
        boolean zSafeUnbox7;
        boolean zDUI85;
        String str2;
        boolean zSafeUnbox8;
        boolean z15;
        String str3;
        boolean zSafeUnbox9;
        boolean z16;
        boolean zSafeUnbox10;
        boolean z17;
        boolean zSafeUnbox11;
        boolean zOZ7qYn3;
        boolean zSafeUnbox12;
        String strZDWsfFRp4;
        CharSequence charSequenceAXYSYCVY3;
        boolean zDUI86;
        String strELbhX59K;
        Boolean boolIvfTYNl;
        boolean zOZ7qYn4;
        String strEszJ2B0a4;
        Boolean boolIvfTYNl2;
        AfGFIA receiverNameLiveData;
        Boolean boolIvfTYNl3;
        AfGFIA showShimmerView;
        Boolean boolIvfTYNl4;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Ctz0A ctz0A = this.mFragment;
        EBDViewModel eBDViewModel = this.mViewModel;
        if ((j10 & 163968) != 0) {
            AfGFIA allowKeyboardOpen = ctz0A != null ? ctz0A.getAllowKeyboardOpen() : null;
            updateLiveDataRegistration(7, allowKeyboardOpen);
            zSafeUnbox = androidx.databinding.VI3TfJlk.safeUnbox(allowKeyboardOpen != null ? (Boolean) allowKeyboardOpen.getValue() : null);
        } else {
            zSafeUnbox = false;
        }
        long j15 = 198656;
        if ((245587 & j10) != 0) {
            if ((j10 & 196609) != 0) {
                AfGFIA accountNumberLiveData = eBDViewModel != null ? eBDViewModel.getAccountNumberLiveData() : null;
                updateLiveDataRegistration(0, accountNumberLiveData);
                EBDViewModel.RFQ3AA8 rfq3aa8 = accountNumberLiveData != null ? (EBDViewModel.RFQ3AA8) accountNumberLiveData.getValue() : null;
                if (rfq3aa8 != null) {
                    strEszJ2B0a = rfq3aa8.eszJ2B0a();
                    zOZ7qYn = rfq3aa8.oZ7qYn();
                    strZDWsfFRp = rfq3aa8.zDWsfFRp();
                    boolIvfTYNl4 = rfq3aa8.ivfTYNl();
                } else {
                    zOZ7qYn = false;
                    boolIvfTYNl4 = null;
                    strEszJ2B0a = null;
                    strZDWsfFRp = null;
                }
                zSafeUnbox11 = androidx.databinding.VI3TfJlk.safeUnbox(boolIvfTYNl4);
            } else {
                zSafeUnbox11 = false;
                zOZ7qYn = false;
                strEszJ2B0a = null;
                strZDWsfFRp = null;
            }
            if ((j10 & 196672) != 0) {
                if (eBDViewModel != null) {
                    showShimmerView = eBDViewModel.getShowShimmerView();
                    j11 = 0;
                } else {
                    j11 = 0;
                    showShimmerView = null;
                }
                updateLiveDataRegistration(6, showShimmerView);
                zSafeUnbox4 = androidx.databinding.VI3TfJlk.safeUnbox(showShimmerView != null ? (Boolean) showShimmerView.getValue() : null);
                zSafeUnbox5 = androidx.databinding.VI3TfJlk.safeUnbox(Boolean.valueOf(!zSafeUnbox4));
            } else {
                j11 = 0;
                zSafeUnbox4 = false;
                zSafeUnbox5 = false;
            }
            if ((j10 & 196864) != j11) {
                if (eBDViewModel != null) {
                    receiverNameLiveData = eBDViewModel.getReceiverNameLiveData();
                    j12 = 163968;
                } else {
                    j12 = 163968;
                    receiverNameLiveData = null;
                }
                updateLiveDataRegistration(8, receiverNameLiveData);
                EBDViewModel.RFQ3AA8 rfq3aa9 = receiverNameLiveData != null ? (EBDViewModel.RFQ3AA8) receiverNameLiveData.getValue() : null;
                if (rfq3aa9 != null) {
                    zOsx7Pl0E = rfq3aa9.osx7Pl0E();
                    charSequenceAXYSYCVY = rfq3aa9.aXYSYCVY();
                    boolIvfTYNl3 = rfq3aa9.ivfTYNl();
                    zOZ7qYn3 = rfq3aa9.oZ7qYn();
                    strEszJ2B0a2 = rfq3aa9.eszJ2B0a();
                    zDUI84 = rfq3aa9.dUI84();
                    strZDWsfFRp2 = rfq3aa9.zDWsfFRp();
                } else {
                    zOsx7Pl0E = false;
                    zOZ7qYn3 = false;
                    zDUI84 = false;
                    strZDWsfFRp2 = null;
                    charSequenceAXYSYCVY = null;
                    boolIvfTYNl3 = null;
                    strEszJ2B0a2 = null;
                }
                zSafeUnbox2 = androidx.databinding.VI3TfJlk.safeUnbox(boolIvfTYNl3);
            } else {
                j12 = 163968;
                zOsx7Pl0E = false;
                zSafeUnbox2 = false;
                zOZ7qYn3 = false;
                zDUI84 = false;
                strZDWsfFRp2 = null;
                charSequenceAXYSYCVY = null;
                strEszJ2B0a2 = null;
            }
            long j16 = j10 & 201232;
            if (j16 != j11) {
                AfGFIA ifscLiveData = eBDViewModel != null ? eBDViewModel.getIfscLiveData() : null;
                updateLiveDataRegistration(9, ifscLiveData);
                EBDViewModel.RFQ3AA8 rfq3aa10 = ifscLiveData != null ? (EBDViewModel.RFQ3AA8) ifscLiveData.getValue() : null;
                if ((j10 & 197120) != j11) {
                    if (rfq3aa10 != null) {
                        strZDWsfFRp3 = rfq3aa10.zDWsfFRp();
                        charSequenceAXYSYCVY2 = rfq3aa10.aXYSYCVY();
                        strEszJ2B0a3 = rfq3aa10.eszJ2B0a();
                        boolIvfTYNl2 = rfq3aa10.ivfTYNl();
                        zDUI85 = rfq3aa10.dUI84();
                    } else {
                        strZDWsfFRp3 = null;
                        charSequenceAXYSYCVY2 = null;
                        strEszJ2B0a3 = null;
                        boolIvfTYNl2 = null;
                        zDUI85 = false;
                    }
                    zSafeUnbox7 = androidx.databinding.VI3TfJlk.safeUnbox(boolIvfTYNl2);
                } else {
                    strZDWsfFRp3 = null;
                    charSequenceAXYSYCVY2 = null;
                    strEszJ2B0a3 = null;
                    zSafeUnbox7 = false;
                    zDUI85 = false;
                }
                zOZ7qYn2 = rfq3aa10 != null ? rfq3aa10.oZ7qYn() : false;
                if (j16 != j11) {
                    j10 = zOZ7qYn2 ? j10 | 524288 : j10 | 262144;
                }
            } else {
                zOZ7qYn2 = false;
                strZDWsfFRp3 = null;
                charSequenceAXYSYCVY2 = null;
                strEszJ2B0a3 = null;
                zSafeUnbox7 = false;
                zDUI85 = false;
            }
            if ((j10 & 230402) != j11) {
                AfGFIA showCopyPasteBanner = eBDViewModel != null ? eBDViewModel.getShowCopyPasteBanner() : null;
                j13 = 204800;
                updateLiveDataRegistration(10, showCopyPasteBanner);
                zSafeUnbox3 = androidx.databinding.VI3TfJlk.safeUnbox(showCopyPasteBanner != null ? (Boolean) showCopyPasteBanner.getValue() : null);
                if ((j10 & 230400) != j11) {
                    j10 |= zSafeUnbox3 ? 2097152L : 1048576L;
                }
                z13 = !zSafeUnbox3;
                if ((j10 & 230402) != j11) {
                    j10 |= !zSafeUnbox3 ? 134217728L : 67108864L;
                }
            } else {
                j13 = 204800;
                zSafeUnbox3 = false;
                z13 = false;
            }
            if ((j10 & 198656) != j11) {
                AfGFIA showBankNameAndOptions = eBDViewModel != null ? eBDViewModel.getShowBankNameAndOptions() : null;
                updateLiveDataRegistration(11, showBankNameAndOptions);
                zSafeUnbox12 = androidx.databinding.VI3TfJlk.safeUnbox(showBankNameAndOptions != null ? (Boolean) showBankNameAndOptions.getValue() : null);
                zSafeUnbox6 = androidx.databinding.VI3TfJlk.safeUnbox(Boolean.valueOf(!zSafeUnbox12));
            } else {
                j15 = 198656;
                zSafeUnbox12 = false;
                zSafeUnbox6 = false;
            }
            if ((j10 & j13) != j11) {
                AfGFIA bankNameLiveData = eBDViewModel != null ? eBDViewModel.getBankNameLiveData() : null;
                boolean z18 = zSafeUnbox12;
                updateLiveDataRegistration(13, bankNameLiveData);
                EBDViewModel.RFQ3AA8 rfq3aa11 = bankNameLiveData != null ? (EBDViewModel.RFQ3AA8) bankNameLiveData.getValue() : null;
                if (rfq3aa11 != null) {
                    charSequenceAXYSYCVY3 = rfq3aa11.aXYSYCVY();
                    zDUI86 = rfq3aa11.dUI84();
                    strELbhX59K = rfq3aa11.eLbhX59K();
                    boolIvfTYNl = rfq3aa11.ivfTYNl();
                    zOZ7qYn4 = rfq3aa11.oZ7qYn();
                    strEszJ2B0a4 = rfq3aa11.eszJ2B0a();
                    strZDWsfFRp4 = rfq3aa11.zDWsfFRp();
                } else {
                    strZDWsfFRp4 = null;
                    charSequenceAXYSYCVY3 = null;
                    zDUI86 = false;
                    strELbhX59K = null;
                    boolIvfTYNl = null;
                    zOZ7qYn4 = false;
                    strEszJ2B0a4 = null;
                }
                z10 = z18;
                z11 = zOZ7qYn3;
                charSequence = charSequenceAXYSYCVY3;
                z12 = zSafeUnbox11;
                z14 = zDUI86;
                str2 = strELbhX59K;
                zSafeUnbox8 = androidx.databinding.VI3TfJlk.safeUnbox(boolIvfTYNl);
                z15 = zOZ7qYn4;
                str3 = strEszJ2B0a4;
                str = strZDWsfFRp4;
            } else {
                z10 = zSafeUnbox12;
                z11 = zOZ7qYn3;
                z12 = zSafeUnbox11;
                z14 = false;
                str2 = null;
                zSafeUnbox8 = false;
                z15 = false;
                str3 = null;
                charSequence = null;
                str = null;
            }
            j14 = j10;
        } else {
            j11 = 0;
            j12 = 163968;
            j15 = 198656;
            j13 = 204800;
            j14 = j10;
            zOZ7qYn = false;
            strEszJ2B0a = null;
            z10 = false;
            strZDWsfFRp = null;
            zDUI84 = false;
            charSequenceAXYSYCVY = null;
            zSafeUnbox2 = false;
            strZDWsfFRp2 = null;
            zOsx7Pl0E = false;
            z11 = false;
            strEszJ2B0a2 = null;
            z12 = false;
            zSafeUnbox3 = false;
            z13 = false;
            charSequence = null;
            str = null;
            zSafeUnbox4 = false;
            zSafeUnbox5 = false;
            zOZ7qYn2 = false;
            strZDWsfFRp3 = null;
            zSafeUnbox6 = false;
            z14 = false;
            charSequenceAXYSYCVY2 = null;
            strEszJ2B0a3 = null;
            zSafeUnbox7 = false;
            zDUI85 = false;
            str2 = null;
            zSafeUnbox8 = false;
            z15 = false;
            str3 = null;
        }
        boolean enableClipboardFunctionality = ((j14 & 136314880) == j11 || ctz0A == null) ? false : ctz0A.getEnableClipboardFunctionality();
        if ((j14 & 524288) != j11) {
            AfGFIA showFindIfscBtn = eBDViewModel != null ? eBDViewModel.getShowFindIfscBtn() : null;
            updateLiveDataRegistration(12, showFindIfscBtn);
            zSafeUnbox9 = androidx.databinding.VI3TfJlk.safeUnbox(showFindIfscBtn != null ? (Boolean) showFindIfscBtn.getValue() : null);
        } else {
            z10 = z10;
            zSafeUnbox9 = false;
        }
        long j17 = j14 & 201232;
        if (j17 != j11) {
            if (!zOZ7qYn2) {
                zSafeUnbox9 = false;
            }
            if (j17 != j11) {
                j14 = zSafeUnbox9 ? j14 | 8388608 : j14 | 4194304;
            }
        } else {
            zSafeUnbox9 = false;
        }
        boolean z19 = ((j14 & 230400) == j11 || !zSafeUnbox3) ? false : enableClipboardFunctionality;
        long j18 = j14 & 230402;
        if (j18 != j11) {
            if (!z13) {
                enableClipboardFunctionality = false;
            }
            if (j18 != j11) {
                j14 = enableClipboardFunctionality ? j14 | 33554432 : j14 | 16777216;
            }
        } else {
            enableClipboardFunctionality = false;
        }
        if ((j14 & 33554432) != j11) {
            AfGFIA showCopiedTextBox = eBDViewModel != null ? eBDViewModel.getShowCopiedTextBox() : null;
            updateLiveDataRegistration(1, showCopiedTextBox);
            z16 = !androidx.databinding.VI3TfJlk.safeUnbox(showCopiedTextBox != null ? (Boolean) showCopiedTextBox.getValue() : null);
        } else {
            zSafeUnbox9 = zSafeUnbox9;
            z16 = false;
        }
        if ((j14 & 8388608) != j11) {
            AfGFIA showFindIfscGtm = eBDViewModel != null ? eBDViewModel.getShowFindIfscGtm() : null;
            updateLiveDataRegistration(4, showFindIfscGtm);
            zSafeUnbox10 = androidx.databinding.VI3TfJlk.safeUnbox(showFindIfscGtm != null ? (Boolean) showFindIfscGtm.getValue() : null);
        } else {
            zSafeUnbox10 = false;
        }
        long j19 = j14 & 201232;
        if (j19 == j11 || !zSafeUnbox9) {
            zSafeUnbox10 = false;
        }
        long j20 = j14 & 230402;
        if (j20 != j11) {
            if (!enableClipboardFunctionality) {
                z16 = false;
            }
            z17 = z16;
        } else {
            z17 = false;
        }
        if ((j14 & 196609) != j11) {
            com.paytm.android.ebd.utils.HicDZW.m7KrVcu(this.bankAccountNumber, zOZ7qYn);
            com.paytm.android.ebd.utils.HicDZW.jAM6dcNA(this.bankAccountNumber, z12, strEszJ2B0a);
            cozkde5.XbU7b.osx7Pl0E(this.mboundView4, strZDWsfFRp);
        }
        if ((j14 & j12) != j11) {
            this.etReceiverName.setClickable(zSafeUnbox);
            this.etReceiverName.setCursorVisible(zSafeUnbox);
            this.etReceiverName.setFocusable(zSafeUnbox);
            this.etReceiverName.setFocusableInTouchMode(zSafeUnbox);
            this.mboundView12.setClickable(zSafeUnbox);
            this.mboundView12.setCursorVisible(zSafeUnbox);
            this.mboundView12.setFocusable(zSafeUnbox);
            this.mboundView12.setFocusableInTouchMode(zSafeUnbox);
            this.mboundView4.setClickable(zSafeUnbox);
            this.mboundView4.setCursorVisible(zSafeUnbox);
            this.mboundView4.setFocusable(zSafeUnbox);
            this.mboundView4.setFocusableInTouchMode(zSafeUnbox);
        }
        if ((j14 & 196864) != j11) {
            this.etReceiverName.setEnabled(zOsx7Pl0E);
            cozkde5.XbU7b.osx7Pl0E(this.etReceiverName, strZDWsfFRp2);
            this.ptilAccountHolderName.setEnabled(zOsx7Pl0E);
            com.paytm.android.ebd.utils.HicDZW.m7KrVcu(this.ptilAccountHolderName, z11);
            com.paytm.android.ebd.utils.HicDZW.jAM6dcNA(this.ptilAccountHolderName, zSafeUnbox2, strEszJ2B0a2);
            com.paytm.android.ebd.utils.HicDZW.kOOHmYh(this.ptilAccountHolderName, zDUI84, charSequenceAXYSYCVY);
        }
        if ((j14 & 196608) != j11) {
            this.getCopiedTextTop.setViewModel(eBDViewModel);
            this.proceedButtonTop.setViewModel(eBDViewModel);
            this.tvCopiedText.setViewModel(eBDViewModel);
        }
        if ((j14 & 163840) != j11) {
            this.getCopiedTextTop.setFragment(ctz0A);
            this.proceedButtonTop.setFragment(ctz0A);
            this.tvCopiedText.setFragment(ctz0A);
        }
        if ((j14 & 131072) != j11) {
            this.getCopiedTextTop.getRoot().setOnClickListener(this.mCallback2);
            this.ivBankLogo.setOnClickListener(this.mCallback4);
            this.ivCopyBtn.setOnClickListener(this.mCallback1);
            this.mboundView6.setOnClickListener(this.mCallback3);
            this.tvBankName.setOnClickListener(this.mCallback5);
            this.tvLabelChangeBank.setOnClickListener(this.mCallback6);
        }
        if ((j14 & 230400) != j11) {
            com.paytm.android.ebd.utils.HicDZW.uTIfLNK0(this.getCopiedTextTop.getRoot(), z19);
        }
        if ((j14 & j15) != j11) {
            boolean z20 = z10;
            com.paytm.android.ebd.utils.HicDZW.m7KrVcu(this.ivBankLogo, z20);
            this.ptilBankName.setExpandedHintEnabled(zSafeUnbox6);
            com.paytm.android.ebd.utils.HicDZW.m7KrVcu(this.tvBankName, z20);
            com.paytm.android.ebd.utils.HicDZW.m7KrVcu(this.tvLabelChangeBank, z20);
        }
        if (j20 != j11) {
            com.paytm.android.ebd.utils.HicDZW.fIz14cTt(this.ivCopyBtn, z17);
        }
        if ((j14 & 197120) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.mboundView12, strZDWsfFRp3);
            com.paytm.android.ebd.utils.HicDZW.m7KrVcu(this.ptilIFSC, zOZ7qYn2);
            com.paytm.android.ebd.utils.HicDZW.jAM6dcNA(this.ptilIFSC, zSafeUnbox7, strEszJ2B0a3);
            com.paytm.android.ebd.utils.HicDZW.fk0tr(this.tvIfscHelperText, charSequenceAXYSYCVY2);
            com.paytm.android.ebd.utils.HicDZW.m7KrVcu(this.tvIfscHelperText, zDUI85);
        }
        if ((j14 & 196672) != j11) {
            boolean z21 = zSafeUnbox5;
            com.paytm.android.ebd.utils.HicDZW.m7KrVcu(this.mboundView17, z21);
            com.paytm.android.ebd.utils.HicDZW.m7KrVcu(this.proceedButtonTop.getRoot(), z21);
            com.paytm.android.ebd.utils.HicDZW.m7KrVcu(this.rvChats, z21);
            com.paytm.android.ebd.utils.HicDZW.m7KrVcu(this.shimmerMtEbdLayout.getRoot(), zSafeUnbox4);
        }
        if ((j14 & j13) != j11) {
            this.ptilBankName.setHint(str2);
            com.paytm.android.ebd.utils.HicDZW.m7KrVcu(this.ptilBankName, z15);
            com.paytm.android.ebd.utils.HicDZW.jAM6dcNA(this.ptilBankName, zSafeUnbox8, str3);
            cozkde5.XbU7b.osx7Pl0E(this.tvBankName, str);
            com.paytm.android.ebd.utils.HicDZW.fk0tr(this.tvBankNameHelperLabel, charSequence);
            com.paytm.android.ebd.utils.HicDZW.m7KrVcu(this.tvBankNameHelperLabel, z14);
        }
        if (j19 != j11) {
            com.paytm.android.ebd.utils.HicDZW.m7KrVcu(this.tvLabelIFSC, zSafeUnbox10);
        }
        androidx.databinding.VI3TfJlk.executeBindingsOn(this.tvCopiedText);
        androidx.databinding.VI3TfJlk.executeBindingsOn(this.shimmerMtEbdLayout);
        androidx.databinding.VI3TfJlk.executeBindingsOn(this.getCopiedTextTop);
        androidx.databinding.VI3TfJlk.executeBindingsOn(this.proceedButtonTop);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.tvCopiedText.hasPendingBindings() || this.shimmerMtEbdLayout.hasPendingBindings() || this.getCopiedTextTop.hasPendingBindings() || this.proceedButtonTop.hasPendingBindings();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 131072L;
        }
        this.tvCopiedText.invalidateAll();
        this.shimmerMtEbdLayout.invalidateAll();
        this.getCopiedTextTop.invalidateAll();
        this.proceedButtonTop.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        switch (i10) {
            case 0:
                return onChangeViewModelAccountNumberLiveData((AfGFIA) obj, i11);
            case 1:
                return onChangeViewModelShowCopiedTextBox((AfGFIA) obj, i11);
            case 2:
                return onChangeShimmerMtEbdLayout((EbdShimmerLayoutBinding) obj, i11);
            case 3:
                return onChangeGetCopiedTextTop((LayoutEbdGetCopiedTextBinding) obj, i11);
            case 4:
                return onChangeViewModelShowFindIfscGtm((AfGFIA) obj, i11);
            case 5:
                return onChangeProceedButtonTop((ProceedButtonLayoutBinding) obj, i11);
            case 6:
                return onChangeViewModelShowShimmerView((AfGFIA) obj, i11);
            case 7:
                return onChangeFragmentAllowKeyboardOpen((AfGFIA) obj, i11);
            case 8:
                return onChangeViewModelReceiverNameLiveData((AfGFIA) obj, i11);
            case 9:
                return onChangeViewModelIfscLiveData((AfGFIA) obj, i11);
            case 10:
                return onChangeViewModelShowCopyPasteBanner((AfGFIA) obj, i11);
            case 11:
                return onChangeViewModelShowBankNameAndOptions((AfGFIA) obj, i11);
            case 12:
                return onChangeViewModelShowFindIfscBtn((AfGFIA) obj, i11);
            case 13:
                return onChangeViewModelBankNameLiveData((AfGFIA) obj, i11);
            case 14:
                return onChangeTvCopiedText((LayoutEbdCopiedTextBinding) obj, i11);
            default:
                return false;
        }
    }

    @Override // com.paytm.android.pd.databinding.EbdLayoutBinding
    public void setFragment(Ctz0A ctz0A) {
        this.mFragment = ctz0A;
        synchronized (this) {
            this.mDirtyFlags |= 32768;
        }
        notifyPropertyChanged(p760z3.MY3jR.aXYSYCVY);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.tvCopiedText.setLifecycleOwner(rkdvoZ);
        this.shimmerMtEbdLayout.setLifecycleOwner(rkdvoZ);
        this.getCopiedTextTop.setLifecycleOwner(rkdvoZ);
        this.proceedButtonTop.setLifecycleOwner(rkdvoZ);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (p760z3.MY3jR.aXYSYCVY == i10) {
            setFragment((Ctz0A) obj);
            return true;
        }
        if (p760z3.MY3jR.eLbhX59K != i10) {
            return false;
        }
        setViewModel((EBDViewModel) obj);
        return true;
    }

    @Override // com.paytm.android.pd.databinding.EbdLayoutBinding
    public void setViewModel(EBDViewModel eBDViewModel) {
        this.mViewModel = eBDViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 65536;
        }
        notifyPropertyChanged(p760z3.MY3jR.eLbhX59K);
        super.requestRebind();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private EbdLayoutBindingImpl(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        EBDTextInputLayout eBDTextInputLayout = (EBDTextInputLayout) objArr[3];
        Barrier barrier = (Barrier) objArr[29];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[2];
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) objArr[28];
        EBDTextInputEditText eBDTextInputEditText = (EBDTextInputEditText) objArr[16];
        LayoutEbdGetCopiedTextBinding layoutEbdGetCopiedTextBinding = (LayoutEbdGetCopiedTextBinding) objArr[22];
        ImageView imageView = (ImageView) objArr[25];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArr[7];
        ImageView imageView2 = (ImageView) objArr[1];
        Object obj = objArr[19];
        super(xbU7b, view, 15, eBDTextInputLayout, barrier, constraintLayout, collapsingToolbarLayout, eBDTextInputEditText, layoutEbdGetCopiedTextBinding, imageView, appCompatImageView, imageView2, obj != null ? Gyx10a.eszJ2B0a((View) obj) : null, (CoordinatorLayout) objArr[26], (ProceedButtonLayoutBinding) objArr[23], (EBDTextInputLayout) objArr[15], (EBDTextInputLayout) objArr[5], (EBDTextInputLayout) objArr[11], (ConstraintLayout) objArr[0], (RecyclerView) objArr[18], (EbdShimmerLayoutBinding) objArr[21], (Space) objArr[30], (Space) objArr[31], (AppBarLayout) objArr[27], (ConstraintLayout) objArr[24], (AppCompatTextView) objArr[8], (AppCompatTextView) objArr[10], (LayoutEbdCopiedTextBinding) objArr[20], (AppCompatTextView) objArr[13], (AppCompatTextView) objArr[9], (AppCompatTextView) objArr[14]);
        this.mDirtyFlags = -1L;
        this.bankAccountNumber.setTag(null);
        this.clSubParentContainer.setTag(null);
        this.etReceiverName.setTag(null);
        setContainedBinding(this.getCopiedTextTop);
        this.ivBankLogo.setTag(null);
        this.ivCopyBtn.setTag(null);
        EBDTextInputEditText eBDTextInputEditText2 = (EBDTextInputEditText) objArr[12];
        this.mboundView12 = eBDTextInputEditText2;
        eBDTextInputEditText2.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[17];
        this.mboundView17 = frameLayout;
        frameLayout.setTag(null);
        EBDTextInputEditText eBDTextInputEditText3 = (EBDTextInputEditText) objArr[4];
        this.mboundView4 = eBDTextInputEditText3;
        eBDTextInputEditText3.setTag(null);
        EBDTextInputEditText eBDTextInputEditText4 = (EBDTextInputEditText) objArr[6];
        this.mboundView6 = eBDTextInputEditText4;
        eBDTextInputEditText4.setTag(null);
        setContainedBinding(this.proceedButtonTop);
        this.ptilAccountHolderName.setTag(null);
        this.ptilBankName.setTag(null);
        this.ptilIFSC.setTag(null);
        this.rootView.setTag(null);
        this.rvChats.setTag(null);
        setContainedBinding(this.shimmerMtEbdLayout);
        this.tvBankName.setTag(null);
        this.tvBankNameHelperLabel.setTag(null);
        setContainedBinding(this.tvCopiedText);
        this.tvIfscHelperText.setTag(null);
        this.tvLabelChangeBank.setTag(null);
        this.tvLabelIFSC.setTag(null);
        setRootTag(view);
        this.mCallback2 = new V3.MY3jR(this, 2);
        this.mCallback1 = new V3.MY3jR(this, 1);
        this.mCallback6 = new V3.MY3jR(this, 6);
        this.mCallback5 = new V3.MY3jR(this, 5);
        this.mCallback4 = new V3.MY3jR(this, 4);
        this.mCallback3 = new V3.MY3jR(this, 3);
        invalidateAll();
    }
}
