package p514qp;

import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'MOBILE_RECHARGE' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MY3jR[] $VALUES;
    public static final MY3jR APARTMENT;
    public static final MY3jR BILL_PAYMENT;
    public static final MY3jR BROADBAND_BILL_PAYMENT;
    public static final MY3jR BUS_TICKETS;
    public static final MY3jR CREDIR_CARD;
    public static final C2209MY3jR Companion;
    public static final MY3jR DATA_CARD_RECHARGE;
    public static final MY3jR DONATIONS;
    public static final MY3jR DTH_RECHARGE;
    public static final MY3jR ELECTRICITY_BILL_PAYMENT;
    public static final MY3jR EVENT_TICKETS;
    public static final MY3jR FEE_PAYMENT;
    public static final MY3jR FLIGHT_TICKETS;
    public static final MY3jR FUEL_PAYMENT;
    public static final MY3jR GAS_BILL_PAYMENT;
    public static final MY3jR GIFT_VOUCHER;
    public static final MY3jR HOTEL_BOOKING;
    public static final MY3jR INSURANCE_PREMIUM_PAYMENT;
    public static final MY3jR LANDLINE_BILL_PAYMENT;
    public static final MY3jR LOAN_EMI_PAYMENT;
    public static final MY3jR METRO_RECHARGE;
    public static final MY3jR MOBILE_RECHARGE;
    public static final MY3jR MOVIE_TICKETS;
    public static final MY3jR MUNICIPAL_PAYMENT;
    public static final MY3jR OTHERS;
    public static final MY3jR P2B;
    public static final MY3jR PAYTM_GOLD;
    public static final MY3jR PAY_USING_PAYTM_BANK;
    public static final MY3jR PAY_USING_UPI;
    public static final MY3jR PAY_USING_UPI_6;
    public static final MY3jR PAY_USING_UPI_7;
    public static final MY3jR RECHARGE_BILL_PAYMENT;
    public static final MY3jR RECHARGE_OFFER;
    public static final MY3jR SCAN_PAY;
    public static final MY3jR SEND_MONEY;
    public static final MY3jR TOLL_TAG_RECHARGE;
    public static final MY3jR TRAIN_TICKETS;
    public static final MY3jR TRAVEL_OFFERS;
    public static final MY3jR WALLET_ADD_MONEY;
    public static final MY3jR WATER_BILL_PAYMENT;
    private final int activatScreenCtaID;
    private final int categoryId;
    private final String deeplink;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f4150id;
    private final String image;
    private final int progressCTAId;

    /* JADX INFO: renamed from: qp.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2209MY3jR {
        public /* synthetic */ C2209MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a(int i10) {
            for (MY3jR mY3jR : MY3jR.values()) {
                if (mY3jR.getCategoryId() == i10) {
                    return mY3jR;
                }
            }
            return null;
        }

        public C2209MY3jR() {
        }
    }

    private static final /* synthetic */ MY3jR[] $values() {
        return new MY3jR[]{MOBILE_RECHARGE, DTH_RECHARGE, METRO_RECHARGE, ELECTRICITY_BILL_PAYMENT, PAY_USING_UPI, PAY_USING_UPI_6, PAY_USING_UPI_7, SCAN_PAY, PAY_USING_PAYTM_BANK, SEND_MONEY, RECHARGE_OFFER, BILL_PAYMENT, RECHARGE_BILL_PAYMENT, LANDLINE_BILL_PAYMENT, FEE_PAYMENT, LOAN_EMI_PAYMENT, MUNICIPAL_PAYMENT, FUEL_PAYMENT, INSURANCE_PREMIUM_PAYMENT, DATA_CARD_RECHARGE, WATER_BILL_PAYMENT, GAS_BILL_PAYMENT, PAYTM_GOLD, BROADBAND_BILL_PAYMENT, TOLL_TAG_RECHARGE, MOVIE_TICKETS, TRAIN_TICKETS, BUS_TICKETS, FLIGHT_TICKETS, EVENT_TICKETS, HOTEL_BOOKING, TRAVEL_OFFERS, OTHERS, WALLET_ADD_MONEY, DONATIONS, APARTMENT, CREDIR_CARD, P2B, GIFT_VOUCHER};
    }

    private MY3jR(String str, int i10, int i11, int i12, String str2, int i13, String str3, int i14) {
        super(str, i10);
        this.f4150id = i11;
        this.activatScreenCtaID = i12;
        this.image = str2;
        this.progressCTAId = i13;
        this.deeplink = str3;
        this.categoryId = i14;
    }

    public static EnumEntries<MY3jR> getEntries() {
        return $ENTRIES;
    }

    public static MY3jR valueOf(String str) {
        return (MY3jR) Enum.valueOf(MY3jR.class, str);
    }

    public static MY3jR[] values() {
        return (MY3jR[]) $VALUES.clone();
    }

    public final int getActivatScreenCtaID() {
        return this.activatScreenCtaID;
    }

    public final int getCategoryId() {
        return this.categoryId;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final int getId() {
        return this.f4150id;
    }

    public final String getImage() {
        return this.image;
    }

    public final int getProgressCTAId() {
        return this.progressCTAId;
    }

    static {
        int i10 = Fc.MY3jR.activate_mobile_recharge;
        int i11 = Fc.MY3jR.cash_back_recharge_now;
        MOBILE_RECHARGE = new MY3jR("MOBILE_RECHARGE", 0, 1, i10, "https://assetscdn.paytm.com/images/catalog/wallet/ic_mobile.png", i11, DxFIWmn.XXjXvaCfoCzSIc, 17);
        DTH_RECHARGE = new MY3jR("DTH_RECHARGE", 1, 2, Fc.MY3jR.activate_dth_recharge, "https://assetscdn.paytm.com/images/catalog/wallet/ic_dth.png", i11, "paytmmp://dth?url=https://catalog.paytm.com/v1/mobile/DTH/18", 18);
        METRO_RECHARGE = new MY3jR("METRO_RECHARGE", 2, 3, Fc.MY3jR.activate_metro_recharge, "https://assetscdn.paytm.com/images/catalog/wallet/ic_metro.png", i11, "paytmmp://utility?url=https://catalog.paytm.com/v1/mobile/getproductlist/77409", 77409);
        int i12 = Fc.MY3jR.activate_bill_payment;
        int i13 = Fc.MY3jR.cash_back_pay_now;
        ELECTRICITY_BILL_PAYMENT = new MY3jR("ELECTRICITY_BILL_PAYMENT", 3, 4, i12, "https://assetscdn.paytm.com/images/catalog/wallet/ic_electricity.png", i13, "paytmmp://utility?url=https://catalog.paytm.com/v1/mobile/getproductlist/26", 26);
        int i14 = Fc.MY3jR.activate_upi_payment;
        PAY_USING_UPI = new MY3jR("PAY_USING_UPI", 4, 5, i14, "https://assetscdn.paytm.com/images/catalog/wallet/ic_pay_upi.png", i13, "paytmmp://upi_landing", 0);
        PAY_USING_UPI_6 = new MY3jR("PAY_USING_UPI_6", 5, 6, i14, "https://assetscdn.paytm.com/images/catalog/wallet/ic_pay_upi.png", i13, "paytmmp://upi_landing", 0);
        int i15 = Fc.MY3jR.cash_back_send_money;
        PAY_USING_UPI_7 = new MY3jR("PAY_USING_UPI_7", 6, 7, i14, "https://assetscdn.paytm.com/images/catalog/wallet/ic_pay_upi.png", i15, "paytmmp://upi_landing", 0);
        SCAN_PAY = new MY3jR("SCAN_PAY", 7, 8, Fc.MY3jR.activate_scan_pay, "https://assetscdn.paytm.com/images/catalog/wallet/ic_scan.png", i13, "paytmmp://cash_wallet", 0);
        int i16 = Fc.MY3jR.activate_payment;
        PAY_USING_PAYTM_BANK = new MY3jR("PAY_USING_PAYTM_BANK", 8, 9, i16, "https://assetscdn.paytm.com/images/catalog/wallet/ic_bank.png", i13, "paytmmp://payment_bank?featuretype=bank_landing", 0);
        SEND_MONEY = new MY3jR("SEND_MONEY", 9, 10, Fc.MY3jR.activate_send_money, "https://assetscdn.paytm.com/images/catalog/wallet/ic_pay.png", i15, "paytmmp://cash_wallet", 0);
        RECHARGE_OFFER = new MY3jR("RECHARGE_OFFER", 10, 11, Fc.MY3jR.activate_recharge, "https://assetscdn.paytm.com/images/catalog/wallet/ic_recharges.png", i11, "paytmmp://", 0);
        BILL_PAYMENT = new MY3jR("BILL_PAYMENT", 11, 12, i12, "https://assetscdn.paytm.com/images/catalog/wallet/ic_bill_payments.png", i13, "paytmmp://", 0);
        RECHARGE_BILL_PAYMENT = new MY3jR("RECHARGE_BILL_PAYMENT", 12, 13, i16, "https://assetscdn.paytm.com/images/catalog/wallet/ic_recharges_bill_payments.png", i13, "paytmmp://", 0);
        LANDLINE_BILL_PAYMENT = new MY3jR("LANDLINE_BILL_PAYMENT", 13, 14, i12, "https://assetscdn.paytm.com/images/catalog/wallet/ic_landline.png", i13, "paytmmp://utility?url=https://catalog.paytm.com/v1/mobile/getproductlist/75505", 75505);
        FEE_PAYMENT = new MY3jR("FEE_PAYMENT", 14, 15, Fc.MY3jR.activate_fee_payment, "https://assetscdn.paytm.com/images/catalog/wallet/ic_fees.png", i13, "paytmmp://utility?url=https://catalog.paytm.com/v1/mobile/getproductlist/46007", 46007);
        LOAN_EMI_PAYMENT = new MY3jR("LOAN_EMI_PAYMENT", 15, 16, Fc.MY3jR.activate_emi_payment, "https://assetscdn.paytm.com/images/catalog/wallet/ic_loan.png", i13, "paytmmp://utility?url=https://catalog.paytm.com/v1/mobile/getproductlist/37217", 37217);
        MUNICIPAL_PAYMENT = new MY3jR("MUNICIPAL_PAYMENT", 16, 17, Fc.MY3jR.activate_municipal_payment, "https://assetscdn.paytm.com/images/catalog/wallet/ic_mubnicipal.png", i13, "paytmmp://utility?url=https://catalog.paytm.com/v2/mobile/getproductlist/107730", 107730);
        FUEL_PAYMENT = new MY3jR("FUEL_PAYMENT", 17, 18, Fc.MY3jR.activate_fuel_payment, "https://assetscdn.paytm.com/images/catalog/wallet/ic_petrol.png", i13, "paytmmp://cash_wallet", 0);
        INSURANCE_PREMIUM_PAYMENT = new MY3jR("INSURANCE_PREMIUM_PAYMENT", 18, 19, Fc.MY3jR.activate_premium_payment, "https://assetscdn.paytm.com/images/catalog/wallet/ic_insurance.png", i13, "paytmmp://utility?url=https://catalog.paytm.com/v1/mobile/getproductlist/64739", 64739);
        DATA_CARD_RECHARGE = new MY3jR("DATA_CARD_RECHARGE", 19, 20, Fc.MY3jR.activate_data_card_recharge, "https://assetscdn.paytm.com/images/catalog/wallet/ic_datacard.png", i13, "paytmmp://datacard-prepaid?url=https://catalog.paytm.com/v1/mobile/datacard-prepaid/19", 19);
        WATER_BILL_PAYMENT = new MY3jR("WATER_BILL_PAYMENT", 20, 21, Fc.MY3jR.activate_water_payment, "https://assetscdn.paytm.com/images/catalog/wallet/ic_water.png", i13, "paytmmp://utility?url=https://catalog.paytm.com/v1/mobile/getproductlist/68869", 68869);
        GAS_BILL_PAYMENT = new MY3jR("GAS_BILL_PAYMENT", 21, 22, Fc.MY3jR.activate_gas_payment, "https://assetscdn.paytm.com/images/catalog/wallet/ic_gas.png", i13, "paytmmp://utility?url=https://catalog.paytm.com/v1/mobile/getproductlist/78640", 78640);
        PAYTM_GOLD = new MY3jR("PAYTM_GOLD", 22, 23, Fc.MY3jR.activate_gold_purchase, "https://assetscdn.paytm.com/images/catalog/wallet/group_58.png", Fc.MY3jR.cash_back_buy_now, "paytmmp://digital-gold", 0);
        BROADBAND_BILL_PAYMENT = new MY3jR("BROADBAND_BILL_PAYMENT", 23, 24, i12, "https://assetscdn.paytm.com/images/catalog/wallet/ic_broadband.png", i13, "paytmmp://utility?url=https://catalog.paytm.com/v1/mobile/getproductlist/75505", 75505);
        TOLL_TAG_RECHARGE = new MY3jR("TOLL_TAG_RECHARGE", 24, 25, Fc.MY3jR.activate_toll_tag_recharge, "https://assetscdn.paytm.com/images/catalog/wallet/ic_fastag.png", i11, "paytmmp://utility?url=https://catalog.paytm.com/v1/mobile/getproductlist/100253", 100253);
        int i17 = Fc.MY3jR.activate_movie_booking;
        int i18 = Fc.MY3jR.cash_back_book_now;
        MOVIE_TICKETS = new MY3jR("MOVIE_TICKETS", 25, 26, i17, "https://assetscdn.paytm.com/images/catalog/wallet/ic_movies.png", i18, "paytmmp://movietickets", 80491);
        TRAIN_TICKETS = new MY3jR("TRAIN_TICKETS", 26, 27, Fc.MY3jR.activate_train_tkt_booking, "https://assetscdn.paytm.com/images/catalog/wallet/ic_train.png", i18, "paytmmp://trainticket", 82653);
        BUS_TICKETS = new MY3jR("BUS_TICKETS", 27, 28, Fc.MY3jR.activate_bus_tkt_booking, "https://assetscdn.paytm.com/images/catalog/wallet/ic_bus.png", i18, "paytmmp://busticket", 25173);
        FLIGHT_TICKETS = new MY3jR("FLIGHT_TICKETS", 28, 29, Fc.MY3jR.activate_flight_tkt_booking, "https://assetscdn.paytm.com/images/catalog/wallet/ic_flights.png", i18, "paytmmp://flightticket", 69089);
        EVENT_TICKETS = new MY3jR("EVENT_TICKETS", 29, 30, Fc.MY3jR.activate_event_tkt_booking, "https://assetscdn.paytm.com/images/catalog/wallet/ic_events.png", i18, "paytmmp://events", 0);
        HOTEL_BOOKING = new MY3jR("HOTEL_BOOKING", 30, 31, Fc.MY3jR.activate_hotel_booking, "https://assetscdn.paytm.com/images/catalog/wallet/ic_hotels.png", i18, "paytmmp://hotel-booking", 0);
        int i19 = Fc.MY3jR.activate_travel_booking;
        TRAVEL_OFFERS = new MY3jR("TRAVEL_OFFERS", 31, 32, i19, "https://assetscdn.paytm.com/images/catalog/wallet/ic_travel.png", i18, "paytmmp://", 0);
        OTHERS = new MY3jR("OTHERS", 32, 33, Fc.MY3jR.activate_payment_using_paytm, "https://assetscdn.paytm.com/images/catalog/wallet/ic_scan.png", 0, "", 0);
        WALLET_ADD_MONEY = new MY3jR("WALLET_ADD_MONEY", 33, 34, i19, "https://assetscdn.paytm.com/images/catalog/wallet/ic_travel.png", i18, "paytmmp://", 0);
        DONATIONS = new MY3jR("DONATIONS", 34, 35, i19, "https://assetscdn.paytm.com/images/catalog/wallet/ic_travel.png", i18, "paytmmp://", 132935);
        APARTMENT = new MY3jR("APARTMENT", 35, 36, i19, "https://assetscdn.paytm.com/images/catalog/wallet/ic_travel.png", i18, "paytmmp://", 101950);
        CREDIR_CARD = new MY3jR("CREDIR_CARD", 36, 37, i19, "https://assetscdn.paytm.com/images/catalog/wallet/ic_travel.png", i18, "paytmmp://", 156705);
        P2B = new MY3jR("P2B", 37, 38, i19, "https://assetscdn.paytm.com/images/catalog/wallet/ic_travel.png", i18, "paytmmp://", 0);
        GIFT_VOUCHER = new MY3jR(AddMoneyConstants.ADD_MONEY_DESTINATION_GV, 38, 39, i19, "https://assetscdn.paytm.com/images/catalog/wallet/ic_travel.png", i18, "paytmmp://", 0);
        MY3jR[] mY3jRArr$values = $values();
        $VALUES = mY3jRArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(mY3jRArr$values);
        Companion = new C2209MY3jR(null);
    }
}
