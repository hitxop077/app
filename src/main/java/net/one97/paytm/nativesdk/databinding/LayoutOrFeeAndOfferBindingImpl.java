package net.one97.paytm.nativesdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableInt;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.nativesdk.BR;
import net.one97.paytm.nativesdk.orflow.customviews.OrFeesAndOfferViewController;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class LayoutOrFeeAndOfferBindingImpl extends LayoutOrFeeAndOfferBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;

    public LayoutOrFeeAndOfferBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 9, sIncludes, sViewsWithIds));
    }

    private boolean onChangeViewModelConvenienceFeeFeeLabel(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeViewModelDiscountLabel(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        return true;
    }

    private boolean onChangeViewModelMConvFeeVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeViewModelMConvenienceFeeAmount(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    private boolean onChangeViewModelMInstantDiscountAmount(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeViewModelMInstantDiscountVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeViewModelMPlatformFeeAmount(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    private boolean onChangeViewModelMPlatformFeesVisibility(ObservableInt observableInt, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        return true;
    }

    private boolean onChangeViewModelPlatformFeeLabel(JQAVH jqavh, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:41:0x0089  */
    /* JADX WARN: Code duplicated, block: B:44:0x0090  */
    /* JADX WARN: Code duplicated, block: B:45:0x0095  */
    /* JADX WARN: Code duplicated, block: B:48:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00db  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:81:0x0101  */
    /* JADX WARN: Code duplicated, block: B:84:0x0108  */
    /* JADX WARN: Code duplicated, block: B:85:0x010f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0116 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0118  */
    /* JADX WARN: Code duplicated, block: B:90:0x011d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0125  */
    /* JADX WARN: Code duplicated, block: B:94:0x0132  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        long j13;
        int i10;
        int i11;
        String str;
        int i12;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        int i13;
        String str9;
        String str10;
        ObservableInt mPlatformFeesVisibility;
        JQAVH discountLabel;
        JQAVH platformFeeLabel;
        JQAVH mConvenienceFeeAmount;
        JQAVH mPlatformFeeAmount;
        ObservableInt mConvFeeVisibility;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        OrFeesAndOfferViewController orFeesAndOfferViewController = this.mViewModel;
        if ((2047 & j10) != 0) {
            if ((j10 & 1537) == 0) {
                i12 = 0;
            } else {
                ObservableInt mInstantDiscountVisibility = orFeesAndOfferViewController != null ? orFeesAndOfferViewController.getMInstantDiscountVisibility() : null;
                updateRegistration(0, mInstantDiscountVisibility);
                if (mInstantDiscountVisibility != null) {
                    i12 = mInstantDiscountVisibility.get();
                } else {
                    i12 = 0;
                }
            }
            if ((j10 & 1538) == 0) {
                str7 = null;
            } else {
                JQAVH mInstantDiscountAmount = orFeesAndOfferViewController != null ? orFeesAndOfferViewController.getMInstantDiscountAmount() : null;
                updateRegistration(1, mInstantDiscountAmount);
                if (mInstantDiscountAmount != null) {
                    str7 = (String) mInstantDiscountAmount.get();
                } else {
                    str7 = null;
                }
            }
            if ((j10 & 1540) != 0) {
                JQAVH convenienceFeeFeeLabel = orFeesAndOfferViewController != null ? orFeesAndOfferViewController.getConvenienceFeeFeeLabel() : null;
                j12 = 1792;
                updateRegistration(2, convenienceFeeFeeLabel);
                str8 = convenienceFeeFeeLabel != null ? (String) convenienceFeeFeeLabel.get() : null;
                if ((j10 & 1544) == 0) {
                    i13 = 0;
                } else {
                    if (orFeesAndOfferViewController != null) {
                        mConvFeeVisibility = orFeesAndOfferViewController.getMConvFeeVisibility();
                    } else {
                        mConvFeeVisibility = null;
                    }
                    updateRegistration(3, mConvFeeVisibility);
                    if (mConvFeeVisibility != null) {
                        i13 = mConvFeeVisibility.get();
                    } else {
                        i13 = 0;
                    }
                }
                if ((j10 & 1552) != 0) {
                    if (orFeesAndOfferViewController != null) {
                        mPlatformFeeAmount = orFeesAndOfferViewController.getMPlatformFeeAmount();
                    } else {
                        mPlatformFeeAmount = null;
                    }
                    j13 = 1664;
                    updateRegistration(4, mPlatformFeeAmount);
                    str9 = mPlatformFeeAmount != null ? (String) mPlatformFeeAmount.get() : null;
                    if ((j10 & 1568) == 0) {
                        str10 = null;
                    } else {
                        if (orFeesAndOfferViewController != null) {
                            mConvenienceFeeAmount = orFeesAndOfferViewController.getMConvenienceFeeAmount();
                        } else {
                            mConvenienceFeeAmount = null;
                        }
                        updateRegistration(5, mConvenienceFeeAmount);
                        if (mConvenienceFeeAmount != null) {
                            str10 = (String) mConvenienceFeeAmount.get();
                        } else {
                            str10 = null;
                        }
                    }
                    if ((j10 & 1600) != 0) {
                        if (orFeesAndOfferViewController != null) {
                            platformFeeLabel = orFeesAndOfferViewController.getPlatformFeeLabel();
                        } else {
                            platformFeeLabel = null;
                        }
                        j11 = 1600;
                        updateRegistration(6, platformFeeLabel);
                        str5 = platformFeeLabel != null ? (String) platformFeeLabel.get() : null;
                        if ((j10 & j13) == 0) {
                            str6 = null;
                        } else {
                            if (orFeesAndOfferViewController != null) {
                                discountLabel = orFeesAndOfferViewController.getDiscountLabel();
                            } else {
                                discountLabel = null;
                            }
                            updateRegistration(7, discountLabel);
                            if (discountLabel != null) {
                                str6 = (String) discountLabel.get();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j10 & j12) == 0) {
                            String str11 = str9;
                            str3 = str7;
                            i11 = i13;
                            str2 = str8;
                            str = str10;
                            str4 = str11;
                            i10 = 0;
                        } else {
                            if (orFeesAndOfferViewController != null) {
                                mPlatformFeesVisibility = orFeesAndOfferViewController.getMPlatformFeesVisibility();
                            } else {
                                mPlatformFeesVisibility = null;
                            }
                            updateRegistration(8, mPlatformFeesVisibility);
                            if (mPlatformFeesVisibility != null) {
                                i10 = mPlatformFeesVisibility.get();
                                String str12 = str9;
                                str3 = str7;
                                i11 = i13;
                                str2 = str8;
                                str = str10;
                                str4 = str12;
                            } else {
                                String str13 = str9;
                                str3 = str7;
                                i11 = i13;
                                str2 = str8;
                                str = str10;
                                str4 = str13;
                                i10 = 0;
                            }
                        }
                    } else {
                        j11 = 1600;
                    }
                    if ((j10 & j13) == 0) {
                        str6 = null;
                    } else {
                        if (orFeesAndOfferViewController != null) {
                            discountLabel = orFeesAndOfferViewController.getDiscountLabel();
                        } else {
                            discountLabel = null;
                        }
                        updateRegistration(7, discountLabel);
                        if (discountLabel != null) {
                            str6 = (String) discountLabel.get();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j10 & j12) == 0) {
                        String str14 = str9;
                        str3 = str7;
                        i11 = i13;
                        str2 = str8;
                        str = str10;
                        str4 = str14;
                        i10 = 0;
                    } else {
                        if (orFeesAndOfferViewController != null) {
                            mPlatformFeesVisibility = orFeesAndOfferViewController.getMPlatformFeesVisibility();
                        } else {
                            mPlatformFeesVisibility = null;
                        }
                        updateRegistration(8, mPlatformFeesVisibility);
                        if (mPlatformFeesVisibility != null) {
                            i10 = mPlatformFeesVisibility.get();
                            String str15 = str9;
                            str3 = str7;
                            i11 = i13;
                            str2 = str8;
                            str = str10;
                            str4 = str15;
                        } else {
                            String str16 = str9;
                            str3 = str7;
                            i11 = i13;
                            str2 = str8;
                            str = str10;
                            str4 = str16;
                            i10 = 0;
                        }
                    }
                } else {
                    j13 = 1664;
                }
                if ((j10 & 1568) == 0) {
                    str10 = null;
                } else {
                    if (orFeesAndOfferViewController != null) {
                        mConvenienceFeeAmount = orFeesAndOfferViewController.getMConvenienceFeeAmount();
                    } else {
                        mConvenienceFeeAmount = null;
                    }
                    updateRegistration(5, mConvenienceFeeAmount);
                    if (mConvenienceFeeAmount != null) {
                        str10 = (String) mConvenienceFeeAmount.get();
                    } else {
                        str10 = null;
                    }
                }
                if ((j10 & 1600) != 0) {
                    if (orFeesAndOfferViewController != null) {
                        platformFeeLabel = orFeesAndOfferViewController.getPlatformFeeLabel();
                    } else {
                        platformFeeLabel = null;
                    }
                    j11 = 1600;
                    updateRegistration(6, platformFeeLabel);
                    if (platformFeeLabel != null) {
                    }
                    if ((j10 & j13) == 0) {
                        str6 = null;
                    } else {
                        if (orFeesAndOfferViewController != null) {
                            discountLabel = orFeesAndOfferViewController.getDiscountLabel();
                        } else {
                            discountLabel = null;
                        }
                        updateRegistration(7, discountLabel);
                        if (discountLabel != null) {
                            str6 = (String) discountLabel.get();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j10 & j12) == 0) {
                        String str17 = str9;
                        str3 = str7;
                        i11 = i13;
                        str2 = str8;
                        str = str10;
                        str4 = str17;
                        i10 = 0;
                    } else {
                        if (orFeesAndOfferViewController != null) {
                            mPlatformFeesVisibility = orFeesAndOfferViewController.getMPlatformFeesVisibility();
                        } else {
                            mPlatformFeesVisibility = null;
                        }
                        updateRegistration(8, mPlatformFeesVisibility);
                        if (mPlatformFeesVisibility != null) {
                            i10 = mPlatformFeesVisibility.get();
                            String str18 = str9;
                            str3 = str7;
                            i11 = i13;
                            str2 = str8;
                            str = str10;
                            str4 = str18;
                        } else {
                            String str19 = str9;
                            str3 = str7;
                            i11 = i13;
                            str2 = str8;
                            str = str10;
                            str4 = str19;
                            i10 = 0;
                        }
                    }
                } else {
                    j11 = 1600;
                }
                if ((j10 & j13) == 0) {
                    str6 = null;
                } else {
                    if (orFeesAndOfferViewController != null) {
                        discountLabel = orFeesAndOfferViewController.getDiscountLabel();
                    } else {
                        discountLabel = null;
                    }
                    updateRegistration(7, discountLabel);
                    if (discountLabel != null) {
                        str6 = (String) discountLabel.get();
                    } else {
                        str6 = null;
                    }
                }
                if ((j10 & j12) == 0) {
                    String str110 = str9;
                    str3 = str7;
                    i11 = i13;
                    str2 = str8;
                    str = str10;
                    str4 = str110;
                    i10 = 0;
                } else {
                    if (orFeesAndOfferViewController != null) {
                        mPlatformFeesVisibility = orFeesAndOfferViewController.getMPlatformFeesVisibility();
                    } else {
                        mPlatformFeesVisibility = null;
                    }
                    updateRegistration(8, mPlatformFeesVisibility);
                    if (mPlatformFeesVisibility != null) {
                        i10 = mPlatformFeesVisibility.get();
                        String str111 = str9;
                        str3 = str7;
                        i11 = i13;
                        str2 = str8;
                        str = str10;
                        str4 = str111;
                    } else {
                        String str112 = str9;
                        str3 = str7;
                        i11 = i13;
                        str2 = str8;
                        str = str10;
                        str4 = str112;
                        i10 = 0;
                    }
                }
            } else {
                j12 = 1792;
            }
            if ((j10 & 1544) == 0) {
                i13 = 0;
            } else {
                if (orFeesAndOfferViewController != null) {
                    mConvFeeVisibility = orFeesAndOfferViewController.getMConvFeeVisibility();
                } else {
                    mConvFeeVisibility = null;
                }
                updateRegistration(3, mConvFeeVisibility);
                if (mConvFeeVisibility != null) {
                    i13 = mConvFeeVisibility.get();
                } else {
                    i13 = 0;
                }
            }
            if ((j10 & 1552) != 0) {
                if (orFeesAndOfferViewController != null) {
                    mPlatformFeeAmount = orFeesAndOfferViewController.getMPlatformFeeAmount();
                } else {
                    mPlatformFeeAmount = null;
                }
                j13 = 1664;
                updateRegistration(4, mPlatformFeeAmount);
                if (mPlatformFeeAmount != null) {
                }
                if ((j10 & 1568) == 0) {
                    str10 = null;
                } else {
                    if (orFeesAndOfferViewController != null) {
                        mConvenienceFeeAmount = orFeesAndOfferViewController.getMConvenienceFeeAmount();
                    } else {
                        mConvenienceFeeAmount = null;
                    }
                    updateRegistration(5, mConvenienceFeeAmount);
                    if (mConvenienceFeeAmount != null) {
                        str10 = (String) mConvenienceFeeAmount.get();
                    } else {
                        str10 = null;
                    }
                }
                if ((j10 & 1600) != 0) {
                    if (orFeesAndOfferViewController != null) {
                        platformFeeLabel = orFeesAndOfferViewController.getPlatformFeeLabel();
                    } else {
                        platformFeeLabel = null;
                    }
                    j11 = 1600;
                    updateRegistration(6, platformFeeLabel);
                    if (platformFeeLabel != null) {
                    }
                    if ((j10 & j13) == 0) {
                        str6 = null;
                    } else {
                        if (orFeesAndOfferViewController != null) {
                            discountLabel = orFeesAndOfferViewController.getDiscountLabel();
                        } else {
                            discountLabel = null;
                        }
                        updateRegistration(7, discountLabel);
                        if (discountLabel != null) {
                            str6 = (String) discountLabel.get();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j10 & j12) == 0) {
                        String str113 = str9;
                        str3 = str7;
                        i11 = i13;
                        str2 = str8;
                        str = str10;
                        str4 = str113;
                        i10 = 0;
                    } else {
                        if (orFeesAndOfferViewController != null) {
                            mPlatformFeesVisibility = orFeesAndOfferViewController.getMPlatformFeesVisibility();
                        } else {
                            mPlatformFeesVisibility = null;
                        }
                        updateRegistration(8, mPlatformFeesVisibility);
                        if (mPlatformFeesVisibility != null) {
                            i10 = mPlatformFeesVisibility.get();
                            String str114 = str9;
                            str3 = str7;
                            i11 = i13;
                            str2 = str8;
                            str = str10;
                            str4 = str114;
                        } else {
                            String str115 = str9;
                            str3 = str7;
                            i11 = i13;
                            str2 = str8;
                            str = str10;
                            str4 = str115;
                            i10 = 0;
                        }
                    }
                } else {
                    j11 = 1600;
                }
                if ((j10 & j13) == 0) {
                    str6 = null;
                } else {
                    if (orFeesAndOfferViewController != null) {
                        discountLabel = orFeesAndOfferViewController.getDiscountLabel();
                    } else {
                        discountLabel = null;
                    }
                    updateRegistration(7, discountLabel);
                    if (discountLabel != null) {
                        str6 = (String) discountLabel.get();
                    } else {
                        str6 = null;
                    }
                }
                if ((j10 & j12) == 0) {
                    String str116 = str9;
                    str3 = str7;
                    i11 = i13;
                    str2 = str8;
                    str = str10;
                    str4 = str116;
                    i10 = 0;
                } else {
                    if (orFeesAndOfferViewController != null) {
                        mPlatformFeesVisibility = orFeesAndOfferViewController.getMPlatformFeesVisibility();
                    } else {
                        mPlatformFeesVisibility = null;
                    }
                    updateRegistration(8, mPlatformFeesVisibility);
                    if (mPlatformFeesVisibility != null) {
                        i10 = mPlatformFeesVisibility.get();
                        String str117 = str9;
                        str3 = str7;
                        i11 = i13;
                        str2 = str8;
                        str = str10;
                        str4 = str117;
                    } else {
                        String str118 = str9;
                        str3 = str7;
                        i11 = i13;
                        str2 = str8;
                        str = str10;
                        str4 = str118;
                        i10 = 0;
                    }
                }
            } else {
                j13 = 1664;
            }
            if ((j10 & 1568) == 0) {
                str10 = null;
            } else {
                if (orFeesAndOfferViewController != null) {
                    mConvenienceFeeAmount = orFeesAndOfferViewController.getMConvenienceFeeAmount();
                } else {
                    mConvenienceFeeAmount = null;
                }
                updateRegistration(5, mConvenienceFeeAmount);
                if (mConvenienceFeeAmount != null) {
                    str10 = (String) mConvenienceFeeAmount.get();
                } else {
                    str10 = null;
                }
            }
            if ((j10 & 1600) != 0) {
                if (orFeesAndOfferViewController != null) {
                    platformFeeLabel = orFeesAndOfferViewController.getPlatformFeeLabel();
                } else {
                    platformFeeLabel = null;
                }
                j11 = 1600;
                updateRegistration(6, platformFeeLabel);
                if (platformFeeLabel != null) {
                }
                if ((j10 & j13) == 0) {
                    str6 = null;
                } else {
                    if (orFeesAndOfferViewController != null) {
                        discountLabel = orFeesAndOfferViewController.getDiscountLabel();
                    } else {
                        discountLabel = null;
                    }
                    updateRegistration(7, discountLabel);
                    if (discountLabel != null) {
                        str6 = (String) discountLabel.get();
                    } else {
                        str6 = null;
                    }
                }
                if ((j10 & j12) == 0) {
                    String str119 = str9;
                    str3 = str7;
                    i11 = i13;
                    str2 = str8;
                    str = str10;
                    str4 = str119;
                    i10 = 0;
                } else {
                    if (orFeesAndOfferViewController != null) {
                        mPlatformFeesVisibility = orFeesAndOfferViewController.getMPlatformFeesVisibility();
                    } else {
                        mPlatformFeesVisibility = null;
                    }
                    updateRegistration(8, mPlatformFeesVisibility);
                    if (mPlatformFeesVisibility != null) {
                        i10 = mPlatformFeesVisibility.get();
                        String str1110 = str9;
                        str3 = str7;
                        i11 = i13;
                        str2 = str8;
                        str = str10;
                        str4 = str1110;
                    } else {
                        String str1111 = str9;
                        str3 = str7;
                        i11 = i13;
                        str2 = str8;
                        str = str10;
                        str4 = str1111;
                        i10 = 0;
                    }
                }
            } else {
                j11 = 1600;
            }
            if ((j10 & j13) == 0) {
                str6 = null;
            } else {
                if (orFeesAndOfferViewController != null) {
                    discountLabel = orFeesAndOfferViewController.getDiscountLabel();
                } else {
                    discountLabel = null;
                }
                updateRegistration(7, discountLabel);
                if (discountLabel != null) {
                    str6 = (String) discountLabel.get();
                } else {
                    str6 = null;
                }
            }
            if ((j10 & j12) == 0) {
                String str1112 = str9;
                str3 = str7;
                i11 = i13;
                str2 = str8;
                str = str10;
                str4 = str1112;
                i10 = 0;
            } else {
                if (orFeesAndOfferViewController != null) {
                    mPlatformFeesVisibility = orFeesAndOfferViewController.getMPlatformFeesVisibility();
                } else {
                    mPlatformFeesVisibility = null;
                }
                updateRegistration(8, mPlatformFeesVisibility);
                if (mPlatformFeesVisibility != null) {
                    i10 = mPlatformFeesVisibility.get();
                    String str1113 = str9;
                    str3 = str7;
                    i11 = i13;
                    str2 = str8;
                    str = str10;
                    str4 = str1113;
                } else {
                    String str1114 = str9;
                    str3 = str7;
                    i11 = i13;
                    str2 = str8;
                    str = str10;
                    str4 = str1114;
                    i10 = 0;
                }
            }
        } else {
            j11 = 1600;
            j12 = 1792;
            j13 = 1664;
            i10 = 0;
            i11 = 0;
            str = null;
            i12 = 0;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
        }
        if ((j10 & 1544) != 0) {
            this.imgInfoConvFee.setVisibility(i11);
            this.tvConvenienceFeeAmount.setVisibility(i11);
            this.tvConvenienceFeeLabel.setVisibility(i11);
        }
        if ((j10 & j12) != 0) {
            this.imgInfoPlatformFee.setVisibility(i10);
            this.tvPlatformFeeAmount.setVisibility(i10);
            this.tvPlatformFeeLabel.setVisibility(i10);
        }
        if ((j10 & 1568) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvConvenienceFeeAmount, str);
        }
        if ((j10 & 1540) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvConvenienceFeeLabel, str2);
        }
        if ((j10 & 1538) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvInstantDiscountAmount, str3);
        }
        if ((j10 & 1537) != 0) {
            this.tvInstantDiscountAmount.setVisibility(i12);
            this.tvInstantDiscountLabel.setVisibility(i12);
        }
        if ((j10 & j13) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvInstantDiscountLabel, str6);
        }
        if ((j10 & 1552) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvPlatformFeeAmount, str4);
        }
        if ((j10 & j11) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvPlatformFeeLabel, str5);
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
            this.mDirtyFlags = 1024L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        switch (i10) {
            case 0:
                return onChangeViewModelMInstantDiscountVisibility((ObservableInt) obj, i11);
            case 1:
                return onChangeViewModelMInstantDiscountAmount((JQAVH) obj, i11);
            case 2:
                return onChangeViewModelConvenienceFeeFeeLabel((JQAVH) obj, i11);
            case 3:
                return onChangeViewModelMConvFeeVisibility((ObservableInt) obj, i11);
            case 4:
                return onChangeViewModelMPlatformFeeAmount((JQAVH) obj, i11);
            case 5:
                return onChangeViewModelMConvenienceFeeAmount((JQAVH) obj, i11);
            case 6:
                return onChangeViewModelPlatformFeeLabel((JQAVH) obj, i11);
            case 7:
                return onChangeViewModelDiscountLabel((JQAVH) obj, i11);
            case 8:
                return onChangeViewModelMPlatformFeesVisibility((ObservableInt) obj, i11);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.viewModel != i10) {
            return false;
        }
        setViewModel((OrFeesAndOfferViewController) obj);
        return true;
    }

    @Override // net.one97.paytm.nativesdk.databinding.LayoutOrFeeAndOfferBinding
    public void setViewModel(OrFeesAndOfferViewController orFeesAndOfferViewController) {
        this.mViewModel = orFeesAndOfferViewController;
        synchronized (this) {
            this.mDirtyFlags |= 512;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    private LayoutOrFeeAndOfferBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 9, (AppCompatImageView) objArr[5], (AppCompatImageView) objArr[2], (ConstraintLayout) objArr[0], (TextView) objArr[6], (TextView) objArr[4], (TextView) objArr[8], (TextView) objArr[7], (TextView) objArr[3], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.imgInfoConvFee.setTag(null);
        this.imgInfoPlatformFee.setTag(null);
        this.rootView.setTag(null);
        this.tvConvenienceFeeAmount.setTag(null);
        this.tvConvenienceFeeLabel.setTag(null);
        this.tvInstantDiscountAmount.setTag(null);
        this.tvInstantDiscountLabel.setTag(null);
        this.tvPlatformFeeAmount.setTag(null);
        this.tvPlatformFeeLabel.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
