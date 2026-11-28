package com.paytmbank.walletnew;

import android.content.Context;
import android.text.TextUtils;
import com.paytmbank.walletnew.passbook.beans.PBCJRTransaction;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n6gcj6.sMYe.vCeOCsg;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class IY86dI {
    public static final IY86dI eszJ2B0a = new IY86dI();

    public final String aXYSYCVY(PBCJRTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        String mType = transaction.getMType();
        if ((!StringsKt.equals("5", mType, true) && !StringsKt.equals("69", mType, true) && !StringsKt.equals("4", mType, true) && !StringsKt.equals(p497q7.SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL, mType, true)) || TextUtils.isEmpty(transaction.getMTxnDesc1())) {
            if (StringsKt.equals("1", mType, true) && !TextUtils.isEmpty(transaction.getMTxnTo())) {
                return transaction.getMTxnTo();
            }
            if ((StringsKt.equals("7", mType, true) || StringsKt.equals("2", mType, true)) && !TextUtils.isEmpty(transaction.getMTxnFrom())) {
                return transaction.getMTxnFrom();
            }
            if (StringsKt.equals("29", mType, true) && !TextUtils.isEmpty(transaction.getMTxnDesc4())) {
                return transaction.getMTxnDesc4();
            }
            if (!StringsKt.equals("11", mType, true) || TextUtils.isEmpty(transaction.getMTxnDesc4())) {
                return (!StringsKt.equals("50", mType, true) || TextUtils.isEmpty(transaction.getMTxnDesc1())) ? "" : transaction.getMTxnDesc1();
            }
            return transaction.getMTxnDesc4();
        }
        String mTxnDesc1 = transaction.getMTxnDesc1();
        if (mTxnDesc1 != null ? StringsKt.startsWith(mTxnDesc1, "To: ", true) : false) {
            String mTxnDesc2 = transaction.getMTxnDesc1();
            if (mTxnDesc2 == null) {
                return null;
            }
            String strSubstring = mTxnDesc2.substring(4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        String mTxnDesc3 = transaction.getMTxnDesc1();
        Boolean boolValueOf = mTxnDesc3 != null ? Boolean.valueOf(StringsKt.startsWith(mTxnDesc3, "from: ", true)) : null;
        Intrinsics.checkNotNull(boolValueOf);
        if (!boolValueOf.booleanValue()) {
            return transaction.getMTxnDesc1();
        }
        String mTxnDesc4 = transaction.getMTxnDesc1();
        if (mTxnDesc4 == null) {
            return null;
        }
        String strSubstring2 = mTxnDesc4.substring(6);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2;
    }

    public final boolean dUI84(PBCJRTransaction transaction) {
        String str;
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        String mType = transaction.getMType();
        if (mType == null) {
            return false;
        }
        int iHashCode = mType.hashCode();
        if (iHashCode == 49) {
            return mType.equals("1");
        }
        if (iHashCode == 50) {
            return mType.equals("2");
        }
        if (iHashCode == 53) {
            return mType.equals("5");
        }
        if (iHashCode == 1568) {
            return mType.equals("11");
        }
        if (iHashCode == 1598) {
            str = p497q7.SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL;
        } else if (iHashCode == 1600) {
            str = "22";
        } else if (iHashCode == 1635) {
            str = "36";
        } else if (iHashCode == 1669) {
            str = "49";
        } else {
            if (iHashCode == 1691) {
                return mType.equals("50");
            }
            if (iHashCode == 1694) {
                str = "53";
            } else if (iHashCode == 1761) {
                str = "78";
            } else if (iHashCode == 55) {
                str = "7";
            } else if (iHashCode == 56) {
                str = "8";
            } else {
                if (iHashCode == 1606) {
                    return mType.equals("28");
                }
                if (iHashCode == 1607) {
                    return mType.equals("29");
                }
                if (iHashCode == 1730) {
                    str = "68";
                } else {
                    if (iHashCode == 1731) {
                        return mType.equals("69");
                    }
                    if (iHashCode == 1755) {
                        return mType.equals(p497q7.SFMiYa.TRAINS_VIRTICAL_ID);
                    }
                    if (iHashCode != 1756) {
                        switch (iHashCode) {
                            case 1570:
                                return mType.equals("13");
                            case 1571:
                                return mType.equals("14");
                            case 1572:
                                return mType.equals("15");
                            case 1573:
                                return mType.equals(AddMoneyConstants.ADD_MONEY_CASHBACK_VERTICAL_ID);
                            default:
                                switch (iHashCode) {
                                    case 1664:
                                        return mType.equals("44");
                                    case 1665:
                                        str = "45";
                                        break;
                                    case 1666:
                                        str = "46";
                                        break;
                                    case 1667:
                                        return mType.equals("47");
                                    default:
                                        switch (iHashCode) {
                                            case 1696:
                                                str = "55";
                                                break;
                                            case 1697:
                                                str = "56";
                                                break;
                                            case 1698:
                                                str = "57";
                                                break;
                                            default:
                                                return false;
                                        }
                                        break;
                                }
                                break;
                        }
                    } else {
                        str = p497q7.SFMiYa.EVENTS_VERTICAL_ID;
                    }
                }
            }
        }
        mType.equals(str);
        return false;
    }

    public final List eLbhX59K(ArrayList transactionList) {
        Intrinsics.checkNotNullParameter(transactionList, "transactionList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : transactionList) {
            if (!StringsKt.equals(((PBCJRTransaction) obj).getMTxnStatus(), "FAILURE", true)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v0 int, still in use, count: 21, list:
  (r2v0 int) from 0x0018: IF  (r2v0 int) != (49 int)  -> B:6:0x001a A[HIDDEN] (LINE:25)
  (r2v0 int) from 0x001c: IF  (r2v0 int) != (50 int)  -> B:8:0x001e A[HIDDEN] (LINE:29)
  (r2v0 int) from 0x0023: IF  (r2v0 int) != (53 int)  -> B:10:0x0025 A[HIDDEN] (LINE:36)
  (r2v0 int) from 0x0027: IF  (r2v0 int) != (1568 int)  -> B:12:0x0029 A[HIDDEN] (LINE:40)
  (r2v0 int) from 0x002b: IF  (r2v0 int) != (1598 int)  -> B:14:0x002d A[HIDDEN] (LINE:44)
  (r2v0 int) from 0x002f: IF  (r2v0 int) != (1600 int)  -> B:16:0x0031 A[HIDDEN] (LINE:48)
  (r2v0 int) from 0x0033: IF  (r2v0 int) != (1635 int)  -> B:18:0x0035 A[HIDDEN] (LINE:52)
  (r2v0 int) from 0x0037: IF  (r2v0 int) != (1669 int)  -> B:20:0x0039 A[HIDDEN] (LINE:56)
  (r2v0 int) from 0x003b: IF  (r2v0 int) != (1691 int)  -> B:22:0x003d A[HIDDEN] (LINE:60)
  (r2v0 int) from 0x003f: IF  (r2v0 int) != (1694 int)  -> B:24:0x0041 A[HIDDEN] (LINE:64)
  (r2v0 int) from 0x0043: IF  (r2v0 int) != (1761 int)  -> B:26:0x0045 A[HIDDEN] (LINE:68)
  (r2v0 int) from 0x0047: IF  (r2v0 int) != (55 int)  -> B:28:0x0049 A[HIDDEN] (LINE:72)
  (r2v0 int) from 0x004b: IF  (r2v0 int) != (56 int)  -> B:30:0x004d A[HIDDEN] (LINE:76)
  (r2v0 int) from 0x004f: IF  (r2v0 int) != (1606 int)  -> B:32:0x0051 A[HIDDEN] (LINE:80)
  (r2v0 int) from 0x0053: IF  (r2v0 int) != (1607 int)  -> B:34:0x0055 A[HIDDEN] (LINE:84)
  (r2v0 int) from 0x0057: IF  (r2v0 int) != (1730 int)  -> B:36:0x0059 A[HIDDEN] (LINE:88)
  (r2v0 int) from 0x005b: IF  (r2v0 int) != (1731 int)  -> B:38:0x005d A[HIDDEN] (LINE:92)
  (r2v0 int) from 0x005f: IF  (r2v0 int) != (1755 int)  -> B:40:0x0061 A[HIDDEN] (LINE:96)
  (r2v0 int) from 0x0063: IF  (r2v0 int) != (1756 int)  -> B:42:0x0065 A[HIDDEN] (LINE:100)
  (r2v0 int) from 0x0068: SWITCH (r2v0 int)
 case 1664: goto B:76:0x00e8
 case 1665: goto B:71:0x00d4
 case 1666: goto B:66:0x00c0
 case 1667: goto B:61:0x00ac
 default: goto B:44:0x006b A[RegionRef:SW:43] (LINE:105)
  (r2v0 int) from 0x006b: SWITCH (r2v0 int)
 case 1696: goto B:56:0x0098
 case 1697: goto B:51:0x0084
 case 1698: goto B:46:0x0070
 default: goto B:204:0x0315 A[RegionRef:SW:44] (LINE:108)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String eszJ2B0a(Context context, PBCJRTransaction transaction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        String mType = transaction.getMType();
        if (mType != null) {
            if (iHashCode != 49) {
                if (iHashCode != 50) {
                    if (iHashCode != 53) {
                        if (iHashCode != 1568) {
                            if (iHashCode != 1598) {
                                if (iHashCode != 1600) {
                                    if (iHashCode != 1635) {
                                        if (iHashCode != 1669) {
                                            if (iHashCode != 1691) {
                                                if (iHashCode != 1694) {
                                                    if (iHashCode != 1761) {
                                                        if (iHashCode != 55) {
                                                            if (iHashCode != 56) {
                                                                if (iHashCode != 1606) {
                                                                    if (iHashCode != 1607) {
                                                                        if (iHashCode != 1730) {
                                                                            if (iHashCode != 1731) {
                                                                                if (iHashCode != 1755) {
                                                                                    if (iHashCode != 1756) {
                                                                                        switch (mType) {
                                                                                            case "13":
                                                                                                String string = context.getString(KOcix7AQ.wallet_passbook_recent_disputed_transactions);
                                                                                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                                                                                return string;
                                                                                            case "14":
                                                                                                String string2 = context.getString(KOcix7AQ.wallet_passbook_recent_disputed_transactions);
                                                                                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                                                                                return string2;
                                                                                            case "15":
                                                                                                String string3 = context.getString(KOcix7AQ.wallet_passbook_recent_disputed_resolutions);
                                                                                                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                                                                                return string3;
                                                                                            case "16":
                                                                                                String string4 = context.getString(KOcix7AQ.wallet_passbook_recent_disputed_resolutions);
                                                                                                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                                                                                                return string4;
                                                                                            default:
                                                                                                switch (mType) {
                                                                                                    case 1664:
                                                                                                        if (mType.equals("44")) {
                                                                                                            String string5 = context.getString(KOcix7AQ.wallet_passbook_recent_commission_rollback);
                                                                                                            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                                                                                                            return string5;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 1665:
                                                                                                        if (mType.equals("45")) {
                                                                                                            String string6 = context.getString(KOcix7AQ.wallet_passbook_recent_addition_to_food_wallet);
                                                                                                            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                                                                                                            return string6;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 1666:
                                                                                                        if (mType.equals("46")) {
                                                                                                            String string7 = context.getString(KOcix7AQ.wallet_passbook_recent_addition_to_gift_wallet);
                                                                                                            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                                                                                                            return string7;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 1667:
                                                                                                        if (mType.equals("47")) {
                                                                                                            String string8 = context.getString(KOcix7AQ.wallet_passbook_recent_disputed_resolutions);
                                                                                                            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                                                                                                            return string8;
                                                                                                        }
                                                                                                        break;
                                                                                                    default:
                                                                                                        switch (iHashCode) {
                                                                                                            case 1696:
                                                                                                                if (mType.equals("55")) {
                                                                                                                    String string9 = context.getString(KOcix7AQ.wallet_passbook_recent_addition_to_loyality_wallet);
                                                                                                                    Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                                                                                                                    return string9;
                                                                                                                }
                                                                                                                break;
                                                                                                            case 1697:
                                                                                                                if (mType.equals("56")) {
                                                                                                                    String string10 = context.getString(KOcix7AQ.wallet_passbook_recent_addition_to_allowance_wallet);
                                                                                                                    Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                                                                                                                    return string10;
                                                                                                                }
                                                                                                                break;
                                                                                                            case 1698:
                                                                                                                if (mType.equals("57")) {
                                                                                                                    String string11 = context.getString(KOcix7AQ.wallet_passbook_recent_addition_to_fuel_wallet);
                                                                                                                    Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                                                                                                                    return string11;
                                                                                                                }
                                                                                                                break;
                                                                                                        }
                                                                                                        break;
                                                                                                }
                                                                                        }
                                                                                    } else if (mType.equals(p497q7.SFMiYa.EVENTS_VERTICAL_ID)) {
                                                                                        String string12 = context.getString(KOcix7AQ.wallet_passbook_recent_addition_to_communication_wallet);
                                                                                        Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                                                                                        return string12;
                                                                                    }
                                                                                } else if (mType.equals(p497q7.SFMiYa.TRAINS_VIRTICAL_ID)) {
                                                                                    String string13 = context.getString(KOcix7AQ.wallet_passbook_recent_lien_deductions);
                                                                                    Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
                                                                                    return string13;
                                                                                }
                                                                            } else if (mType.equals("69")) {
                                                                                if (StringsKt.equals("DR", transaction.getMTxnType(), true)) {
                                                                                    String string14 = context.getString(KOcix7AQ.wallet_passbook_recent_transaction_with_merchant);
                                                                                    Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
                                                                                    return string14;
                                                                                }
                                                                                String string15 = context.getString(KOcix7AQ.wallet_passbook_recent_payment_from_, aXYSYCVY(transaction));
                                                                                Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
                                                                                return string15;
                                                                            }
                                                                        } else if (mType.equals("68")) {
                                                                            String string16 = context.getString(KOcix7AQ.wallet_passbook_recent_gift_vouchers);
                                                                            Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
                                                                            return string16;
                                                                        }
                                                                    } else if (mType.equals("29")) {
                                                                        String string17 = context.getString(KOcix7AQ.wallet_passbook_recent_transfers_from_wallet_to_bank);
                                                                        Intrinsics.checkNotNullExpressionValue(string17, "getString(...)");
                                                                        return string17;
                                                                    }
                                                                } else if (mType.equals("28")) {
                                                                    String string18 = context.getString(KOcix7AQ.wallet_passbook_cashback_rollbacks_from_wallet);
                                                                    Intrinsics.checkNotNullExpressionValue(string18, "getString(...)");
                                                                    return string18;
                                                                }
                                                            } else if (mType.equals("8")) {
                                                                String string19 = context.getString(KOcix7AQ.wallet_passbook_recent_rollbacks);
                                                                Intrinsics.checkNotNullExpressionValue(string19, "getString(...)");
                                                                return string19;
                                                            }
                                                        } else if (mType.equals("7")) {
                                                            String string20 = context.getString(KOcix7AQ.wallet_passbook_cashback_received);
                                                            Intrinsics.checkNotNullExpressionValue(string20, "getString(...)");
                                                            return string20;
                                                        }
                                                    } else if (mType.equals("78")) {
                                                        String string21 = context.getString(KOcix7AQ.wallet_passbook_recent_lien_refunds);
                                                        Intrinsics.checkNotNullExpressionValue(string21, "getString(...)");
                                                        return string21;
                                                    }
                                                } else if (mType.equals("53")) {
                                                    String string22 = context.getString(KOcix7AQ.wallet_passbook_auto_add_money_to_wallet_transactions);
                                                    Intrinsics.checkNotNullExpressionValue(string22, "getString(...)");
                                                    return string22;
                                                }
                                            } else if (mType.equals("50")) {
                                                String string23 = context.getString(KOcix7AQ.wallet_passbook_recent_transactions);
                                                Intrinsics.checkNotNullExpressionValue(string23, "getString(...)");
                                                return string23;
                                            }
                                        } else if (mType.equals("49")) {
                                            String string24 = context.getString(KOcix7AQ.wallet_passbook_recent_addition_to_toll_wallet);
                                            Intrinsics.checkNotNullExpressionValue(string24, "getString(...)");
                                            return string24;
                                        }
                                    } else if (mType.equals("36")) {
                                        String string25 = context.getString(KOcix7AQ.wallet_passbook_add_money_to_wallet_via_cash);
                                        Intrinsics.checkNotNullExpressionValue(string25, "getString(...)");
                                        return string25;
                                    }
                                } else if (mType.equals("22")) {
                                    String string26 = context.getString(KOcix7AQ.wallet_passbook_recent_on_hold_transactions);
                                    Intrinsics.checkNotNullExpressionValue(string26, "getString(...)");
                                    return string26;
                                }
                            } else if (mType.equals(p497q7.SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL)) {
                                String string27 = context.getString(KOcix7AQ.wallet_passbook_add_money_to_wallet_transactions);
                                Intrinsics.checkNotNullExpressionValue(string27, "getString(...)");
                                return string27;
                            }
                        } else if (mType.equals("11")) {
                            String string28 = context.getString(KOcix7AQ.wallet_passbook_recents_refund_to_source);
                            Intrinsics.checkNotNullExpressionValue(string28, "getString(...)");
                            return string28;
                        }
                    } else if (mType.equals("5")) {
                        if (StringsKt.equals("DR", transaction.getMTxnType(), true)) {
                            String string29 = context.getString(KOcix7AQ.wallet_passbook_recent_transaction_with_, aXYSYCVY(transaction));
                            Intrinsics.checkNotNullExpressionValue(string29, "getString(...)");
                            return string29;
                        }
                        String string30 = context.getString(KOcix7AQ.wallet_passbook_recent_transaction_with_, aXYSYCVY(transaction));
                        Intrinsics.checkNotNullExpressionValue(string30, "getString(...)");
                        return string30;
                    }
                } else if (mType.equals("2")) {
                    String string31 = context.getString(KOcix7AQ.wallet_passbook_recent_transaction_with_, aXYSYCVY(transaction));
                    Intrinsics.checkNotNullExpressionValue(string31, "getString(...)");
                    return string31;
                }
            } else if (mType.equals("1")) {
                String string32 = context.getString(KOcix7AQ.wallet_passbook_recent_transaction_with_, aXYSYCVY(transaction));
                Intrinsics.checkNotNullExpressionValue(string32, "getString(...)");
                return string32;
            }
        }
        String string33 = context.getString(KOcix7AQ.wallet_passbook_wallet_recent);
        Intrinsics.checkNotNullExpressionValue(string33, "getString(...)");
        return string33;
    }

    public final boolean ivfTYNl(PBCJRTransaction transaction) {
        String str;
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        String mType = transaction.getMType();
        if (mType == null) {
            return false;
        }
        int iHashCode = mType.hashCode();
        if (iHashCode == 49) {
            return mType.equals("1");
        }
        if (iHashCode == 50) {
            return mType.equals("2");
        }
        if (iHashCode == 53) {
            return mType.equals("5");
        }
        if (iHashCode == 1568) {
            str = "11";
        } else {
            if (iHashCode == 1598) {
                return mType.equals(p497q7.SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL);
            }
            if (iHashCode == 1600) {
                str = "22";
            } else {
                if (iHashCode == 1635) {
                    return mType.equals("36");
                }
                if (iHashCode == 1669) {
                    return mType.equals("49");
                }
                if (iHashCode == 1691) {
                    str = "50";
                } else {
                    if (iHashCode == 1694) {
                        return mType.equals("53");
                    }
                    if (iHashCode == 1761) {
                        return mType.equals("78");
                    }
                    if (iHashCode == 55) {
                        return mType.equals("7");
                    }
                    if (iHashCode == 56) {
                        return mType.equals("8");
                    }
                    if (iHashCode == 1606) {
                        str = "28";
                    } else if (iHashCode == 1607) {
                        str = "29";
                    } else {
                        if (iHashCode == 1730) {
                            return mType.equals("68");
                        }
                        if (iHashCode == 1731) {
                            return mType.equals("69");
                        }
                        if (iHashCode == 1755) {
                            str = p497q7.SFMiYa.TRAINS_VIRTICAL_ID;
                        } else {
                            if (iHashCode == 1756) {
                                return mType.equals(p497q7.SFMiYa.EVENTS_VERTICAL_ID);
                            }
                            switch (iHashCode) {
                                case 1570:
                                    return mType.equals("13");
                                case 1571:
                                    return mType.equals("14");
                                case 1572:
                                    return mType.equals("15");
                                case 1573:
                                    return mType.equals(AddMoneyConstants.ADD_MONEY_CASHBACK_VERTICAL_ID);
                                default:
                                    switch (iHashCode) {
                                        case 1664:
                                            str = "44";
                                            break;
                                        case 1665:
                                            return mType.equals("45");
                                        case 1666:
                                            return mType.equals("46");
                                        case 1667:
                                            return mType.equals("47");
                                        default:
                                            switch (iHashCode) {
                                                case 1696:
                                                    return mType.equals("55");
                                                case 1697:
                                                    return mType.equals("56");
                                                case 1698:
                                                    return mType.equals("57");
                                                default:
                                                    return false;
                                            }
                                    }
                                    break;
                            }
                        }
                    }
                }
            }
        }
        mType.equals(str);
        return false;
    }

    public final String oZ7qYn(Context context, PBCJRTransaction transaction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        String mType = transaction.getMType();
        if (mType != null) {
            int iHashCode = mType.hashCode();
            if (iHashCode != 1568) {
                if (iHashCode != 1570) {
                    if (iHashCode != 1606) {
                        if (iHashCode != 1664) {
                            if (iHashCode == 1755 && mType.equals(p497q7.SFMiYa.TRAINS_VIRTICAL_ID)) {
                                String string = context.getString(KOcix7AQ.wallet_passbook_lien_deductions);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                return string;
                            }
                        } else if (mType.equals("44")) {
                            String string2 = context.getString(KOcix7AQ.wallet_passbook_pass_commission_reversed);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            return string2;
                        }
                    } else if (mType.equals("28")) {
                        String string3 = context.getString(KOcix7AQ.wallet_passbook_pass_cashback_reversed);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        return string3;
                    }
                } else if (mType.equals("13")) {
                    String string4 = context.getString(KOcix7AQ.wallet_passbook_money_disputed);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    return string4;
                }
            } else if (mType.equals("11")) {
                String string5 = context.getString(KOcix7AQ.wallet_passbook_refunds_to_source);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                return string5;
            }
        }
        String string6 = context.getString(KOcix7AQ.wallet_passbook_money_sent);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        return string6;
    }

    public final String osx7Pl0E(Context context, PBCJRTransaction transaction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        String mType = transaction.getMType();
        if (mType != null) {
            int iHashCode = mType.hashCode();
            if (iHashCode != 55) {
                if (iHashCode != 56) {
                    if (iHashCode != 1570) {
                        if (iHashCode != 1598) {
                            if (iHashCode != 1635) {
                                if (iHashCode != 1694) {
                                    if (iHashCode != 1730) {
                                        if (iHashCode == 1761 && mType.equals("78")) {
                                            String string = context.getString(KOcix7AQ.wallet_passbook_lien_refunds);
                                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                            return string;
                                        }
                                    } else if (mType.equals("68")) {
                                        String string2 = context.getString(KOcix7AQ.wallet_passbook_money_added);
                                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                        return string2;
                                    }
                                } else if (mType.equals("53")) {
                                    String string3 = context.getString(KOcix7AQ.wallet_passbook_money_added);
                                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                    return string3;
                                }
                            } else if (mType.equals("36")) {
                                String string4 = context.getString(KOcix7AQ.wallet_passbook_cash_added);
                                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                                return string4;
                            }
                        } else if (mType.equals(p497q7.SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL)) {
                            String string5 = context.getString(KOcix7AQ.wallet_passbook_money_added);
                            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                            return string5;
                        }
                    } else if (mType.equals("13")) {
                        String string6 = context.getString(KOcix7AQ.wallet_passbook_disputes_resolved);
                        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                        return string6;
                    }
                } else if (mType.equals("8")) {
                    String string7 = context.getString(KOcix7AQ.wallet_passbook_rollback_received);
                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                    return string7;
                }
            } else if (mType.equals("7")) {
                String string8 = context.getString(KOcix7AQ.wallet_passbook_cashback_received);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                return string8;
            }
        }
        String string9 = context.getString(KOcix7AQ.wallet_passbook_money_received);
        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
        return string9;
    }

    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v0 int, still in use, count: 21, list:
  (r2v0 int) from 0x0019: IF  (r2v0 int) != (49 int)  -> B:6:0x001b A[HIDDEN] (LINE:26)
  (r2v0 int) from 0x001d: IF  (r2v0 int) != (50 int)  -> B:8:0x001f A[HIDDEN] (LINE:30)
  (r2v0 int) from 0x0024: IF  (r2v0 int) != (53 int)  -> B:10:0x0026 A[HIDDEN] (LINE:37)
  (r2v0 int) from 0x0028: IF  (r2v0 int) != (1568 int)  -> B:12:0x002a A[HIDDEN] (LINE:41)
  (r2v0 int) from 0x002c: IF  (r2v0 int) != (1598 int)  -> B:14:0x002e A[HIDDEN] (LINE:45)
  (r2v0 int) from 0x0030: IF  (r2v0 int) != (1600 int)  -> B:16:0x0032 A[HIDDEN] (LINE:49)
  (r2v0 int) from 0x0034: IF  (r2v0 int) != (1635 int)  -> B:18:0x0036 A[HIDDEN] (LINE:53)
  (r2v0 int) from 0x0038: IF  (r2v0 int) != (1669 int)  -> B:20:0x003a A[HIDDEN] (LINE:57)
  (r2v0 int) from 0x003c: IF  (r2v0 int) != (1691 int)  -> B:22:0x003e A[HIDDEN] (LINE:61)
  (r2v0 int) from 0x0040: IF  (r2v0 int) != (1694 int)  -> B:24:0x0042 A[HIDDEN] (LINE:65)
  (r2v0 int) from 0x0044: IF  (r2v0 int) != (1761 int)  -> B:26:0x0046 A[HIDDEN] (LINE:69)
  (r2v0 int) from 0x0048: IF  (r2v0 int) != (55 int)  -> B:28:0x004a A[HIDDEN] (LINE:73)
  (r2v0 int) from 0x004c: IF  (r2v0 int) != (56 int)  -> B:30:0x004e A[HIDDEN] (LINE:77)
  (r2v0 int) from 0x0050: IF  (r2v0 int) != (1606 int)  -> B:32:0x0052 A[HIDDEN] (LINE:81)
  (r2v0 int) from 0x0054: IF  (r2v0 int) != (1607 int)  -> B:34:0x0056 A[HIDDEN] (LINE:85)
  (r2v0 int) from 0x0058: IF  (r2v0 int) != (1730 int)  -> B:36:0x005a A[HIDDEN] (LINE:89)
  (r2v0 int) from 0x005c: IF  (r2v0 int) != (1731 int)  -> B:38:0x005e A[HIDDEN] (LINE:93)
  (r2v0 int) from 0x0060: IF  (r2v0 int) != (1755 int)  -> B:40:0x0062 A[HIDDEN] (LINE:97)
  (r2v0 int) from 0x0064: IF  (r2v0 int) != (1756 int)  -> B:42:0x0066 A[HIDDEN] (LINE:101)
  (r2v0 int) from 0x0069: SWITCH (r2v0 int)
 case 1664: goto B:76:0x00e9
 case 1665: goto B:71:0x00d5
 case 1666: goto B:66:0x00c1
 case 1667: goto B:61:0x00ad
 default: goto B:44:0x006c A[RegionRef:SW:43] (LINE:107)
  (r2v0 int) from 0x006c: SWITCH (r2v0 int)
 case 1696: goto B:56:0x0099
 case 1697: goto B:51:0x0085
 case 1698: goto B:46:0x0071
 default: goto B:204:0x0317 A[RegionRef:SW:44] (LINE:110)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String zDWsfFRp(Context context, PBCJRTransaction transaction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        String mType = transaction.getMType();
        String str = vCeOCsg.UjjF;
        if (mType != null) {
            if (iHashCode != 49) {
                if (iHashCode != 50) {
                    if (iHashCode != 53) {
                        if (iHashCode != 1568) {
                            if (iHashCode != 1598) {
                                if (iHashCode != 1600) {
                                    if (iHashCode != 1635) {
                                        if (iHashCode != 1669) {
                                            if (iHashCode != 1691) {
                                                if (iHashCode != 1694) {
                                                    if (iHashCode != 1761) {
                                                        if (iHashCode != 55) {
                                                            if (iHashCode != 56) {
                                                                if (iHashCode != 1606) {
                                                                    if (iHashCode != 1607) {
                                                                        if (iHashCode != 1730) {
                                                                            if (iHashCode != 1731) {
                                                                                if (iHashCode != 1755) {
                                                                                    if (iHashCode != 1756) {
                                                                                        switch (mType) {
                                                                                            case "13":
                                                                                                String string = context.getString(KOcix7AQ.wallet_passbook_recent_disputes);
                                                                                                Intrinsics.checkNotNullExpressionValue(string, str);
                                                                                                return string;
                                                                                            case "14":
                                                                                                String string2 = context.getString(KOcix7AQ.wallet_passbook_recent_disputes);
                                                                                                Intrinsics.checkNotNullExpressionValue(string2, str);
                                                                                                return string2;
                                                                                            case "15":
                                                                                                String string3 = context.getString(KOcix7AQ.wallet_passbook_recent_disputed_resolutions);
                                                                                                Intrinsics.checkNotNullExpressionValue(string3, str);
                                                                                                return string3;
                                                                                            case "16":
                                                                                                String string4 = context.getString(KOcix7AQ.wallet_passbook_recent_disputed_resolutions);
                                                                                                Intrinsics.checkNotNullExpressionValue(string4, str);
                                                                                                return string4;
                                                                                            default:
                                                                                                switch (mType) {
                                                                                                    case 1664:
                                                                                                        if (mType.equals("44")) {
                                                                                                            String string5 = context.getString(KOcix7AQ.wallet_passbook_recent_commission_rollback);
                                                                                                            Intrinsics.checkNotNullExpressionValue(string5, str);
                                                                                                            return string5;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 1665:
                                                                                                        if (mType.equals("45")) {
                                                                                                            String string6 = context.getString(KOcix7AQ.wallet_passbook_recent_additions);
                                                                                                            Intrinsics.checkNotNullExpressionValue(string6, str);
                                                                                                            return string6;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 1666:
                                                                                                        if (mType.equals("46")) {
                                                                                                            String string7 = context.getString(KOcix7AQ.wallet_passbook_recent_additions);
                                                                                                            Intrinsics.checkNotNullExpressionValue(string7, str);
                                                                                                            return string7;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 1667:
                                                                                                        if (mType.equals("47")) {
                                                                                                            String string8 = context.getString(KOcix7AQ.wallet_passbook_recent_disputed_resolutions);
                                                                                                            Intrinsics.checkNotNullExpressionValue(string8, str);
                                                                                                            return string8;
                                                                                                        }
                                                                                                        break;
                                                                                                    default:
                                                                                                        switch (iHashCode) {
                                                                                                            case 1696:
                                                                                                                if (mType.equals("55")) {
                                                                                                                    String string9 = context.getString(KOcix7AQ.wallet_passbook_recent_additions);
                                                                                                                    Intrinsics.checkNotNullExpressionValue(string9, str);
                                                                                                                    return string9;
                                                                                                                }
                                                                                                                break;
                                                                                                            case 1697:
                                                                                                                if (mType.equals("56")) {
                                                                                                                    String string10 = context.getString(KOcix7AQ.wallet_passbook_recent_additions);
                                                                                                                    Intrinsics.checkNotNullExpressionValue(string10, str);
                                                                                                                    return string10;
                                                                                                                }
                                                                                                                break;
                                                                                                            case 1698:
                                                                                                                if (mType.equals("57")) {
                                                                                                                    String string11 = context.getString(KOcix7AQ.wallet_passbook_recent_additions);
                                                                                                                    Intrinsics.checkNotNullExpressionValue(string11, str);
                                                                                                                    return string11;
                                                                                                                }
                                                                                                                break;
                                                                                                        }
                                                                                                        break;
                                                                                                }
                                                                                        }
                                                                                    } else if (mType.equals(p497q7.SFMiYa.EVENTS_VERTICAL_ID)) {
                                                                                        String string12 = context.getString(KOcix7AQ.wallet_passbook_recent_additions);
                                                                                        Intrinsics.checkNotNullExpressionValue(string12, str);
                                                                                        return string12;
                                                                                    }
                                                                                } else if (mType.equals(p497q7.SFMiYa.TRAINS_VIRTICAL_ID)) {
                                                                                    String string13 = context.getString(KOcix7AQ.wallet_passbook_recent_lien_deductions);
                                                                                    Intrinsics.checkNotNullExpressionValue(string13, str);
                                                                                    return string13;
                                                                                }
                                                                            } else if (mType.equals("69")) {
                                                                                if (StringsKt.equals("DR", transaction.getMTxnType(), true)) {
                                                                                    String string14 = context.getString(KOcix7AQ.wallet_passbook_recent_transaction_with_merchant);
                                                                                    Intrinsics.checkNotNullExpressionValue(string14, str);
                                                                                    return string14;
                                                                                }
                                                                                String string15 = context.getString(KOcix7AQ.wallet_passbook_recent_payment_from_, aXYSYCVY(transaction));
                                                                                Intrinsics.checkNotNullExpressionValue(string15, str);
                                                                                return string15;
                                                                            }
                                                                        } else if (mType.equals("68")) {
                                                                            String string16 = context.getString(KOcix7AQ.wallet_passbook_recent_gift_vouchers);
                                                                            Intrinsics.checkNotNullExpressionValue(string16, str);
                                                                            return string16;
                                                                        }
                                                                    } else if (mType.equals("29")) {
                                                                        String string17 = context.getString(KOcix7AQ.wallet_passbook_recent_transfers_to_bank);
                                                                        Intrinsics.checkNotNullExpressionValue(string17, str);
                                                                        return string17;
                                                                    }
                                                                } else if (mType.equals(unxpZGuGQEiNMG.tGpIhES)) {
                                                                    String string18 = context.getString(KOcix7AQ.wallet_passbook_recent_cashbacks_rollbacks);
                                                                    Intrinsics.checkNotNullExpressionValue(string18, str);
                                                                    return string18;
                                                                }
                                                            } else if (mType.equals("8")) {
                                                                String string19 = context.getString(KOcix7AQ.wallet_passbook_recent_rollbacks);
                                                                Intrinsics.checkNotNullExpressionValue(string19, str);
                                                                return string19;
                                                            }
                                                        } else if (mType.equals("7")) {
                                                            String string20 = context.getString(KOcix7AQ.wallet_passbook_recent_cashbacks);
                                                            Intrinsics.checkNotNullExpressionValue(string20, str);
                                                            return string20;
                                                        }
                                                    } else if (mType.equals("78")) {
                                                        String string21 = context.getString(KOcix7AQ.wallet_passbook_recent_lien_refunds);
                                                        Intrinsics.checkNotNullExpressionValue(string21, str);
                                                        return string21;
                                                    }
                                                } else if (mType.equals("53")) {
                                                    String string22 = context.getString(KOcix7AQ.wallet_passbook_recent_automatic_wallet_topups);
                                                    Intrinsics.checkNotNullExpressionValue(string22, str);
                                                    return string22;
                                                }
                                            } else if (mType.equals("50")) {
                                                String string23 = context.getString(KOcix7AQ.wallet_passbook_recent_lifafa_sent);
                                                Intrinsics.checkNotNullExpressionValue(string23, str);
                                                return string23;
                                            }
                                        } else if (mType.equals("49")) {
                                            String string24 = context.getString(KOcix7AQ.wallet_passbook_recent_additions);
                                            Intrinsics.checkNotNullExpressionValue(string24, str);
                                            return string24;
                                        }
                                    } else if (mType.equals("36")) {
                                        String string25 = context.getString(KOcix7AQ.wallet_passbook_recent_cash_topups);
                                        Intrinsics.checkNotNullExpressionValue(string25, str);
                                        return string25;
                                    }
                                } else if (mType.equals("22")) {
                                    String string26 = context.getString(KOcix7AQ.wallet_passbook_recent_on_hold_transactions);
                                    Intrinsics.checkNotNullExpressionValue(string26, str);
                                    return string26;
                                }
                            } else if (mType.equals(p497q7.SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL)) {
                                String string27 = context.getString(KOcix7AQ.wallet_passbook_recent_wallet_topups);
                                Intrinsics.checkNotNullExpressionValue(string27, str);
                                return string27;
                            }
                        } else if (mType.equals("11")) {
                            String string28 = context.getString(KOcix7AQ.wallet_passbook_recents_refund_to_source);
                            Intrinsics.checkNotNullExpressionValue(string28, str);
                            return string28;
                        }
                    } else if (mType.equals("5")) {
                        if (StringsKt.equals("DR", transaction.getMTxnType(), true)) {
                            String string29 = context.getString(KOcix7AQ.wallet_passbook_recent_transaction_with_, aXYSYCVY(transaction));
                            Intrinsics.checkNotNullExpressionValue(string29, str);
                            return string29;
                        }
                        String string30 = context.getString(KOcix7AQ.wallet_passbook_recent_transaction_with_, aXYSYCVY(transaction));
                        Intrinsics.checkNotNullExpressionValue(string30, str);
                        return string30;
                    }
                } else if (mType.equals("2")) {
                    String string31 = context.getString(KOcix7AQ.wallet_passbook_recent_transaction_with_, aXYSYCVY(transaction));
                    Intrinsics.checkNotNullExpressionValue(string31, str);
                    return string31;
                }
            } else if (mType.equals("1")) {
                String string32 = context.getString(KOcix7AQ.wallet_passbook_recent_transaction_with_, aXYSYCVY(transaction));
                Intrinsics.checkNotNullExpressionValue(string32, str);
                return string32;
            }
        }
        String string33 = context.getString(KOcix7AQ.wallet_passbook_wallet_recent);
        Intrinsics.checkNotNullExpressionValue(string33, str);
        return string33;
    }
}
