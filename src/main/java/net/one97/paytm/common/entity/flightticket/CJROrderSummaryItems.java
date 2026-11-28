package net.one97.paytm.common.entity.flightticket;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.common.view.ChargesInfoDetailBottomSheet;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJROrderSummaryItems implements IJRDataModel {

    @SerializedName("action")
    private String action;

    @SerializedName("actions")
    private ArrayList<CJROrderSummaryAction> actions;

    @SerializedName("addon_tnc")
    private String addon_tnc;

    @SerializedName("addon_type")
    private String addon_type;

    @SerializedName("adults")
    private String adults;

    @SerializedName("ancillary_baggage_unit")
    private String ancillary_baggage_unit;

    @SerializedName("ancillary_baggage_weight")
    private long ancillary_baggage_weight;

    @SerializedName("ancillary_category")
    private String ancillary_category;

    @SerializedName("ancillary_code")
    private String ancillary_code;

    @SerializedName("ancillary_id")
    private int ancillary_id;

    @SerializedName("ancillary_name")
    private String ancillary_name;

    @SerializedName("ancillary_sub_category")
    private String ancillary_sub_category;

    @SerializedName("baggage_policy")
    private String baggage_policy;

    @SerializedName("base_fare")
    private String base_fare;

    @SerializedName("booking_class")
    private String booking_class;

    @SerializedName("booking_type")
    private String booking_type;

    @SerializedName(SFMiYa.KEY_PARAM_BUS_CANCELLATION_POLICY)
    private String cancellation_policy;

    @SerializedName("cancellation_protect_bought")
    private String cancellation_protect_bought;

    @SerializedName("cancellation_protect_eligibility")
    private String cancellation_protect_eligibility;

    @SerializedName("cart_checkout_time")
    private String cart_checkout_time;

    @SerializedName("cashback")
    private CJROrderSummaryCashback[] cashback;

    @SerializedName("cashback_credited")
    private String cashback_credited;

    @SerializedName("cashback_credited_text")
    private String cashback_credited_text;

    @SerializedName("cashback_text")
    private String cashback_text;

    @SerializedName("children")
    private String children;

    @SerializedName("contact_info")
    private CJROrderSummaryContactInfo contact_info;

    @SerializedName(ChargesInfoDetailBottomSheet.CONVENIENCE_FEE)
    private String convenience_fee;

    @SerializedName("destination")
    private String destination;

    @SerializedName("destination_airport")
    private String destination_airport;

    @SerializedName(SFMiYa.INTEN_TRAIN_DESTINATION_CITY)
    private String destination_city;

    @SerializedName("destination_country")
    private String destination_country;

    @SerializedName("destination_iata")
    private String destination_iata;

    @SerializedName("direction")
    private String direction;

    @SerializedName("f_Dir")
    private String f_Dir;

    @SerializedName("fare_class")
    private String fare_class;

    @SerializedName("fare_details")
    private CJROrderSummaryFareDetails fare_details;

    @SerializedName("fare_sub_type")
    private String fare_sub_type;

    @SerializedName("fare_sub_type_desc")
    private String fare_sub_type_desc;

    @SerializedName("fare_type")
    private String fare_type;

    @SerializedName("fulfillment")
    private CJROrderSummaryFulfillment fulfillment;

    @SerializedName("hand_baggage_fare")
    private String hand_baggage_fare;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private String f3899id;

    @SerializedName(SFMiYa.INTENT_EXTRA_INFANTS_COUNT)
    private String infants;

    @SerializedName("infoObj")
    private CJROrderSummaryInfoObj infoObj;

    @SerializedName("insurance_id")
    private String insurance_id;

    @SerializedName("insurance_provider")
    private String insurance_provider;

    @SerializedName(SFMiYa.INSURANCE_TYPE)
    private String insurance_type;

    @SerializedName("ios_pass")
    private String ios_pass;

    @SerializedName("isAllSelected")
    private boolean isAllSelected;

    @SerializedName("is_combination")
    private String is_combination;

    @SerializedName("is_international")
    private String is_international;

    @SerializedName("is_multi_provider")
    private String is_multi_provider;

    @SerializedName("is_refundable")
    private String is_refundable;

    @SerializedName("is_roundtrip")
    private String is_roundtrip;

    @SerializedName("item_type")
    private String item_type;

    @SerializedName("journey_details")
    private CJROrderSummaryJourneyDetails journey_details;

    @SerializedName("max_extend_sla")
    private String max_extend_sla;

    @SerializedName("merchant_id")
    private String merchant_id;

    @SerializedName("name")
    private String name;

    @SerializedName("number_of_hops")
    private String number_of_hops;

    @SerializedName("number_of_passengers")
    private String number_of_passengers;

    @SerializedName("number_of_segments")
    private String number_of_segments;

    @SerializedName("onward_airline_type")
    private String onward_airline_type;

    @SerializedName("onward_product_id")
    private String onward_product_id;

    @SerializedName("onward_provider")
    private String onward_provider;

    @SerializedName("onward_service_operator")
    private String onward_service_operator;

    @SerializedName("order_id")
    private String order_id;

    @SerializedName("origin_airport")
    private String origin_airport;

    @SerializedName("origin_city")
    private String origin_city;

    @SerializedName("origin_country")
    private String origin_country;

    @SerializedName("origin_iata")
    private String origin_iata;

    @SerializedName("parent_vertical")
    private String parent_vertical;

    @SerializedName("parent_vertical_label")
    private String parent_vertical_label;

    @SerializedName("pax_info")
    private CJROrderSummaryPaxInfo pax_info;

    @SerializedName("paytm_cashback")
    private String paytm_cashback;

    @SerializedName("price")
    private String price;

    @SerializedName("product")
    private CJROrderSummaryProductDetail product;

    @SerializedName("promo_code")
    private String promo_code;

    @SerializedName("promo_text")
    private String promo_text;

    @SerializedName("quantity")
    private int quantity;

    @SerializedName("requestid")
    private String requestid;

    @SerializedName("return_flow")
    private String return_flow;

    @SerializedName(SFMiYa.KEY_PARAM_BUS_ROUTE)
    private String route;

    @SerializedName("sameTypeAncillaryCount")
    public int sameTypeAncillaryCount = 1;

    @SerializedName("source")
    private String source;

    @SerializedName("status")
    private int status;

    @SerializedName("status_text")
    private String status_text;

    @SerializedName("tap_action")
    private CJROrderSummaryAction tap_action;

    @SerializedName("taxes")
    private String taxes;

    @SerializedName("title")
    private String title;

    @SerializedName("total_cashback")
    private String total_cashback;

    @SerializedName("total_price")
    private String total_price;

    @SerializedName(SFMiYa.KEY_VALIDATION_TRAVEL_DATE)
    private String travel_date;

    @SerializedName("travel_insurance_bought")
    private String travel_insurance_bought;

    @SerializedName("travel_insurance_eligibility")
    private String travel_insurance_eligibility;

    @SerializedName("trip_type")
    private String trip_type;

    @SerializedName("type")
    private String type;

    public ArrayList<CJROrderSummaryAction> getAction() {
        return this.actions;
    }

    public String getAddon_tnc() {
        return this.addon_tnc;
    }

    public String getAddon_type() {
        return this.addon_type;
    }

    public String getAdults() {
        return this.adults;
    }

    public boolean getAllItemsSelected() {
        return this.isAllSelected;
    }

    public String getAncillary_baggage_unit() {
        return this.ancillary_baggage_unit;
    }

    public long getAncillary_baggage_weight() {
        return this.ancillary_baggage_weight;
    }

    public String getAncillary_category() {
        return this.ancillary_category;
    }

    public String getAncillary_code() {
        return this.ancillary_code;
    }

    public int getAncillary_id() {
        return this.ancillary_id;
    }

    public String getAncillary_name() {
        return this.ancillary_name;
    }

    public String getAncillary_sub_category() {
        return this.ancillary_sub_category;
    }

    public String getBaggage_policy() {
        return this.baggage_policy;
    }

    public String getBase_fare() {
        return this.base_fare;
    }

    public String getBooking_class() {
        return this.booking_class;
    }

    public String getBooking_type() {
        return this.booking_type;
    }

    public String getCancellation_policy() {
        return this.cancellation_policy;
    }

    public String getCancellation_protect_bought() {
        return this.cancellation_protect_bought;
    }

    public String getCancellation_protect_eligibility() {
        return this.cancellation_protect_eligibility;
    }

    public String getCart_checkout_time() {
        return this.cart_checkout_time;
    }

    public CJROrderSummaryCashback[] getCashback() {
        return this.cashback;
    }

    public String getCashback_credited() {
        return this.cashback_credited;
    }

    public String getCashback_credited_text() {
        return this.cashback_credited_text;
    }

    public String getCashback_text() {
        return this.cashback_text;
    }

    public String getChildren() {
        return this.children;
    }

    public CJROrderSummaryContactInfo getContact_info() {
        return this.contact_info;
    }

    public String getConvenience_fee() {
        return this.convenience_fee;
    }

    public String getDestination() {
        return this.destination;
    }

    public String getDestination_airport() {
        return this.destination_airport;
    }

    public String getDestination_city() {
        return this.destination_city;
    }

    public String getDestination_country() {
        return this.destination_country;
    }

    public String getDestination_iata() {
        return this.destination_iata;
    }

    public String getDirection() {
        return this.direction;
    }

    public String getF_Dir() {
        return this.f_Dir;
    }

    public String getFare_class() {
        return this.fare_class;
    }

    public CJROrderSummaryFareDetails getFare_details() {
        return this.fare_details;
    }

    public String getFare_sub_type() {
        return this.fare_sub_type;
    }

    public String getFare_sub_type_desc() {
        return this.fare_sub_type_desc;
    }

    public String getFare_type() {
        return this.fare_type;
    }

    public CJROrderSummaryFulfillment getFulfillment() {
        return this.fulfillment;
    }

    public String getHand_baggage_fare() {
        return this.hand_baggage_fare;
    }

    public String getId() {
        return this.f3899id;
    }

    public String getInfants() {
        return this.infants;
    }

    public CJROrderSummaryInfoObj getInfoObj() {
        return this.infoObj;
    }

    public String getInsurance_id() {
        return this.insurance_id;
    }

    public String getInsurance_provider() {
        return this.insurance_provider;
    }

    public String getInsurance_type() {
        return this.insurance_type;
    }

    public String getIos_pass() {
        return this.ios_pass;
    }

    public String getIs_combination() {
        return this.is_combination;
    }

    public String getIs_international() {
        return this.is_international;
    }

    public String getIs_multi_provider() {
        return this.is_multi_provider;
    }

    public String getIs_refundable() {
        return this.is_refundable;
    }

    public String getIs_roundtrip() {
        return this.is_roundtrip;
    }

    public String getItem_type() {
        return this.item_type;
    }

    public CJROrderSummaryJourneyDetails getJourney_details() {
        return this.journey_details;
    }

    public String getMax_extend_sla() {
        return this.max_extend_sla;
    }

    public String getMerchant_id() {
        return this.merchant_id;
    }

    public String getName() {
        return this.name;
    }

    public String getNumber_of_hops() {
        return this.number_of_hops;
    }

    public String getNumber_of_passengers() {
        return this.number_of_passengers;
    }

    public String getNumber_of_segments() {
        return this.number_of_segments;
    }

    public String getOnward_airline_type() {
        return this.onward_airline_type;
    }

    public String getOnward_product_id() {
        return this.onward_product_id;
    }

    public String getOnward_provider() {
        return this.onward_provider;
    }

    public String getOnward_service_operator() {
        return this.onward_service_operator;
    }

    public String getOrderId() {
        return this.order_id;
    }

    public String getOrigin_airport() {
        return this.origin_airport;
    }

    public String getOrigin_city() {
        return this.origin_city;
    }

    public String getOrigin_country() {
        return this.origin_country;
    }

    public String getOrigin_iata() {
        return this.origin_iata;
    }

    public String getParent_vertical() {
        return this.parent_vertical;
    }

    public String getParent_vertical_label() {
        return this.parent_vertical_label;
    }

    public CJROrderSummaryPaxInfo getPax_info() {
        return this.pax_info;
    }

    public String getPaytm_cashback() {
        return this.paytm_cashback;
    }

    public String getPrice() {
        return this.price;
    }

    public CJROrderSummaryProductDetail getProduct() {
        return this.product;
    }

    public String getPromo_code() {
        return this.promo_code;
    }

    public String getPromo_text() {
        return this.promo_text;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public String getRequestid() {
        return this.requestid;
    }

    public String getReturn_flow() {
        return this.return_flow;
    }

    public String getRoute() {
        return this.route;
    }

    public String getSource() {
        return this.source;
    }

    public int getStatus() {
        return this.status;
    }

    public String getStatus_text() {
        return this.status_text;
    }

    public CJROrderSummaryAction getTap_action() {
        return this.tap_action;
    }

    public String getTaxes() {
        return this.taxes;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTotal_cashback() {
        return this.total_cashback;
    }

    public String getTotal_price() {
        return this.total_price;
    }

    public String getTravel_date() {
        return this.travel_date;
    }

    public String getTravel_insurance_bought() {
        return this.travel_insurance_bought;
    }

    public String getTravel_insurance_eligibility() {
        return this.travel_insurance_eligibility;
    }

    public String getTrip_type() {
        return this.trip_type;
    }

    public String getType() {
        return this.type;
    }

    public void setAction(ArrayList<CJROrderSummaryAction> arrayList) {
        this.actions = arrayList;
    }

    public void setAddon_tnc(String str) {
        this.addon_tnc = str;
    }

    public void setAddon_type(String str) {
        this.addon_type = str;
    }

    public void setAdults(String str) {
        this.adults = str;
    }

    public void setAllItemsSelected(boolean z10) {
        this.isAllSelected = z10;
    }

    public void setAncillary_baggage_unit(String str) {
        this.ancillary_baggage_unit = str;
    }

    public void setAncillary_baggage_weight(long j10) {
        this.ancillary_baggage_weight = j10;
    }

    public void setAncillary_category(String str) {
        this.ancillary_category = str;
    }

    public void setAncillary_code(String str) {
        this.ancillary_code = str;
    }

    public void setAncillary_id(int i10) {
        this.ancillary_id = i10;
    }

    public void setAncillary_name(String str) {
        this.ancillary_name = str;
    }

    public void setAncillary_sub_category(String str) {
        this.ancillary_sub_category = str;
    }

    public void setBaggage_policy(String str) {
        this.baggage_policy = str;
    }

    public void setBase_fare(String str) {
        this.base_fare = str;
    }

    public void setBooking_class(String str) {
        this.booking_class = str;
    }

    public void setBooking_type(String str) {
        this.booking_type = str;
    }

    public void setCancellation_policy(String str) {
        this.cancellation_policy = str;
    }

    public void setCancellation_protect_bought(String str) {
        this.cancellation_protect_bought = str;
    }

    public void setCancellation_protect_eligibility(String str) {
        this.cancellation_protect_eligibility = str;
    }

    public void setCart_checkout_time(String str) {
        this.cart_checkout_time = str;
    }

    public void setCashback(CJROrderSummaryCashback[] cJROrderSummaryCashbackArr) {
        this.cashback = cJROrderSummaryCashbackArr;
    }

    public void setCashback_credited(String str) {
        this.cashback_credited = str;
    }

    public void setCashback_credited_text(String str) {
        this.cashback_credited_text = str;
    }

    public void setCashback_text(String str) {
        this.cashback_text = str;
    }

    public void setChildren(String str) {
        this.children = str;
    }

    public void setContact_info(CJROrderSummaryContactInfo cJROrderSummaryContactInfo) {
        this.contact_info = cJROrderSummaryContactInfo;
    }

    public void setConvenience_fee(String str) {
        this.convenience_fee = str;
    }

    public void setDestination(String str) {
        this.destination = str;
    }

    public void setDestination_airport(String str) {
        this.destination_airport = str;
    }

    public void setDestination_city(String str) {
        this.destination_city = str;
    }

    public void setDestination_country(String str) {
        this.destination_country = str;
    }

    public void setDestination_iata(String str) {
        this.destination_iata = str;
    }

    public void setDirection(String str) {
        this.direction = str;
    }

    public void setF_Dir(String str) {
        this.f_Dir = str;
    }

    public void setFare_class(String str) {
        this.fare_class = str;
    }

    public void setFare_details(CJROrderSummaryFareDetails cJROrderSummaryFareDetails) {
        this.fare_details = cJROrderSummaryFareDetails;
    }

    public void setFare_sub_type(String str) {
        this.fare_sub_type = str;
    }

    public void setFare_sub_type_desc(String str) {
        this.fare_sub_type_desc = str;
    }

    public void setFare_type(String str) {
        this.fare_type = str;
    }

    public void setFulfillment(CJROrderSummaryFulfillment cJROrderSummaryFulfillment) {
        this.fulfillment = cJROrderSummaryFulfillment;
    }

    public void setHand_baggage_fare(String str) {
        this.hand_baggage_fare = str;
    }

    public void setId(String str) {
        this.f3899id = str;
    }

    public void setInfants(String str) {
        this.infants = str;
    }

    public void setInfoObj(CJROrderSummaryInfoObj cJROrderSummaryInfoObj) {
        this.infoObj = cJROrderSummaryInfoObj;
    }

    public void setInsurance_id(String str) {
        this.insurance_id = str;
    }

    public void setInsurance_provider(String str) {
        this.insurance_provider = str;
    }

    public void setInsurance_type(String str) {
        this.insurance_type = str;
    }

    public void setIos_pass(String str) {
        this.ios_pass = str;
    }

    public void setIs_combination(String str) {
        this.is_combination = str;
    }

    public void setIs_international(String str) {
        this.is_international = str;
    }

    public void setIs_multi_provider(String str) {
        this.is_multi_provider = str;
    }

    public void setIs_refundable(String str) {
        this.is_refundable = str;
    }

    public void setIs_roundtrip(String str) {
        this.is_roundtrip = str;
    }

    public void setItem_type(String str) {
        this.item_type = str;
    }

    public void setJourney_details(CJROrderSummaryJourneyDetails cJROrderSummaryJourneyDetails) {
        this.journey_details = cJROrderSummaryJourneyDetails;
    }

    public void setMax_extend_sla(String str) {
        this.max_extend_sla = str;
    }

    public void setMerchant_id(String str) {
        this.merchant_id = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNumber_of_hops(String str) {
        this.number_of_hops = str;
    }

    public void setNumber_of_passengers(String str) {
        this.number_of_passengers = str;
    }

    public void setNumber_of_segments(String str) {
        this.number_of_segments = str;
    }

    public void setOnward_airline_type(String str) {
        this.onward_airline_type = str;
    }

    public void setOnward_product_id(String str) {
        this.onward_product_id = str;
    }

    public void setOnward_provider(String str) {
        this.onward_provider = str;
    }

    public void setOnward_service_operator(String str) {
        this.onward_service_operator = str;
    }

    public void setOrderId(String str) {
        this.order_id = str;
    }

    public void setOrigin_airport(String str) {
        this.origin_airport = str;
    }

    public void setOrigin_city(String str) {
        this.origin_city = str;
    }

    public void setOrigin_country(String str) {
        this.origin_country = str;
    }

    public void setOrigin_iata(String str) {
        this.origin_iata = str;
    }

    public void setParent_vertical(String str) {
        this.parent_vertical = str;
    }

    public void setParent_vertical_label(String str) {
        this.parent_vertical_label = str;
    }

    public void setPax_info(CJROrderSummaryPaxInfo cJROrderSummaryPaxInfo) {
        this.pax_info = cJROrderSummaryPaxInfo;
    }

    public void setPaytm_cashback(String str) {
        this.paytm_cashback = str;
    }

    public void setPrice(String str) {
        this.price = str;
    }

    public void setProduct(CJROrderSummaryProductDetail cJROrderSummaryProductDetail) {
        this.product = cJROrderSummaryProductDetail;
    }

    public void setPromo_code(String str) {
        this.promo_code = str;
    }

    public void setPromo_text(String str) {
        this.promo_text = str;
    }

    public void setQuantity(int i10) {
        this.quantity = i10;
    }

    public void setRequestid(String str) {
        this.requestid = str;
    }

    public void setReturn_flow(String str) {
        this.return_flow = str;
    }

    public void setRoute(String str) {
        this.route = str;
    }

    public void setSource(String str) {
        this.source = str;
    }

    public void setStatus(int i10) {
        this.status = i10;
    }

    public void setStatus_text(String str) {
        this.status_text = str;
    }

    public void setTap_action(CJROrderSummaryAction cJROrderSummaryAction) {
        this.tap_action = cJROrderSummaryAction;
    }

    public void setTaxes(String str) {
        this.taxes = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTotal_cashback(String str) {
        this.total_cashback = str;
    }

    public void setTotal_price(String str) {
        this.total_price = str;
    }

    public void setTravel_date(String str) {
        this.travel_date = str;
    }

    public void setTravel_insurance_bought(String str) {
        this.travel_insurance_bought = str;
    }

    public void setTravel_insurance_eligibility(String str) {
        this.travel_insurance_eligibility = str;
    }

    public void setTrip_type(String str) {
        this.trip_type = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
