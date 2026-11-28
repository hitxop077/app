package net.one97.paytm.common.entity.events;

import Ac.RFQ3AA8;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.movies.booking.CJRTaxInfo;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRInputMetaDataModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("address")
    private String address;

    @SerializedName("addressName")
    private String addressName;

    @SerializedName("age")
    private int age;

    @SerializedName("base_price")
    private String base_price;

    @SerializedName("bookingId")
    private String bookingId;

    @SerializedName("boxOffice")
    private CJREventPickupAddressInfo boxOffice;

    @SerializedName(SFMiYa.EMI_CASHBACK_AMOUNT)
    private int cashback_amount;

    @SerializedName("category")
    private String category;

    @SerializedName("cgst")
    private String cgst;

    @SerializedName("citySearched")
    private String citySearched;

    @SerializedName("city_id")
    private int city_id;

    @SerializedName("client_id")
    private int client_id;

    @SerializedName(SFMiYa.CONTACT_MSG)
    private String contact;

    @SerializedName("contact_email")
    private String contact_email;

    @SerializedName("convFee")
    private String convFee;

    @SerializedName("courier")
    private int courier;

    @SerializedName(SFMiYa.CUSTOMER_ID_KEY)
    private String customer_id;

    @SerializedName(RFQ3AA8.GTM_KEY_PDP_MORE_SELLER_SORT_TYPE_DELIVERY_VALUE)
    private Integer delivery;

    @SerializedName("deliveryAddress")
    private CJREventTicketDeliveryAddress deliveryAddress;

    @SerializedName("delivery_charge")
    private double delivery_charge;

    @SerializedName("email")
    private String email;

    @SerializedName("email_id")
    private String email_id;

    @SerializedName("endTime")
    private String endTime;

    @SerializedName("end_date_time")
    private String end_date_time;

    @SerializedName("entityCity")
    private String entityCity;

    @SerializedName("entityId")
    private String entityId;

    @SerializedName("entityName")
    private String entityName;

    @SerializedName(SFMiYa.TAG_ENTITY_TYPE)
    private String entityType;

    @SerializedName("eventsCommission")
    private String eventsCommission;

    @SerializedName("first_name")
    private String first_name;

    @SerializedName("gender")
    private String gender;

    @SerializedName("igst")
    private String igst;

    @SerializedName(SFMiYa.KEY_CONTACT_IMAGEURL)
    private String imageUrl;

    @SerializedName("insiderSeats")
    private List<CJRSelectedInsiderSeats> insiderSeats;

    @SerializedName(SFMiYa.URL_TYPE_INSURANCE)
    private int insurance;

    @SerializedName("insuranceItem")
    private ArrayList<CJRPrevalidateCartItemModel> insuranceItem;

    @SerializedName("insuranceTax")
    private ArrayList<CJRTaxInfo> insuranceTax;

    @SerializedName("insurance_id")
    private int insurance_id;

    @SerializedName("insured_item_price")
    private int insured_item_price;

    @SerializedName("is_rsvp")
    private String isRsvp;

    @SerializedName("is_ticket")
    private boolean is_ticket;

    @SerializedName("items")
    private ArrayList<CJRAddOnItemsForPrevalidate> items;

    @SerializedName("krishiKalyanCess")
    private String krishiKalyanCess;

    @SerializedName("latitude")
    private String latitude;

    @SerializedName("longitude")
    private String longitude;

    @SerializedName("mPin")
    private String mPin;

    @SerializedName(SFMiYa.KEY_MAX_CLAIM_AMOUNT)
    private int max_claim_amount;

    @SerializedName(SDKConstants.KEY_MERCHANT_ID)
    private Integer merchantId;

    @SerializedName(SFMiYa.KEY_SIGNUP_MOBILE)
    private String mobile_num;

    @SerializedName("name")
    private String name;

    @SerializedName("netInsuranceCgst")
    private String netInsuranceCgst;

    @SerializedName("netInsurancePremium")
    private String netInsurancePremium;

    @SerializedName("netInsuranceSgst")
    private String netInsuranceSgst;

    @SerializedName("otherTax")
    private String otherTax;

    @SerializedName("pgCharges")
    private String pgCharges;

    @SerializedName("pincode")
    private String pincode;

    @SerializedName("premium")
    private String premium;

    @SerializedName(SFMiYa.FAV_PRODUCT_ID)
    private String productId;

    @SerializedName("promo_code")
    private String promo_code;

    @SerializedName("promo_description")
    private String promo_description;

    @SerializedName(SFMiYa.KEY_PREPROCESS_PROVIDER_ID)
    private String providerId;

    @SerializedName("providerName")
    private String providerName;

    @SerializedName("providerSeatId")
    private String providerSeatId;

    @SerializedName("request_id")
    private String request_id;

    @SerializedName("sac")
    private String sac;

    @SerializedName("seatMap")
    private Integer seatMap;

    @SerializedName("serviceTax")
    private String serviceTax;

    @SerializedName("sgst")
    private String sgst;

    @SerializedName("startTime")
    private String startTime;

    @SerializedName("start_date_time")
    private String start_date_time;

    @SerializedName("swachBharatCess")
    private String swachBharatCess;

    @SerializedName("tcs")
    private Object tcs;

    @SerializedName("ticketCount")
    private int ticketCount;

    @SerializedName(SFMiYa.KEY_PREPROCESS_TICKET_ID)
    private String ticket_id;

    @SerializedName("totalCGST")
    private String totalCGST;

    @SerializedName("totalCommision")
    private String totalCommision;

    @SerializedName("totalConvFee")
    private String totalConvFee;

    @SerializedName("totalIGST")
    private String totalIGST;

    @SerializedName("totalInsurancePremium")
    private String totalInsurancePremium;

    @SerializedName("totalKrishiKalyanCess")
    private String totalKrishiKalyanCess;

    @SerializedName("totalPgCharges")
    private String totalPgCharges;

    @SerializedName("totalSGST")
    private String totalSGST;

    @SerializedName("totalServiceTax")
    private String totalServiceTax;

    @SerializedName("totalSwachBharatCess")
    private String totalSwachBharatCess;

    @SerializedName("totalTicketPrice")
    private String totalTicketPrice;

    @SerializedName("totalTicketTax")
    private String totalTicketTax;

    @SerializedName("totalconvFeeCGST")
    private String totalconvFeeCGST;

    @SerializedName("totalconvFeeSGST")
    private String totalconvFeeSGST;

    @SerializedName("type")
    private String type;

    @SerializedName(SFMiYa.USER_EMAIL)
    private String user_email;

    @SerializedName("vertical")
    private String vertical;

    @SerializedName("wid")
    private String wid;

    @SerializedName("passenger")
    private ArrayList<ArrayList<EventsInputForm>> passenger = new ArrayList<>();

    @SerializedName("seatInfo")
    private ArrayList<CJRInputSeatInfo> seatInfo = new ArrayList<>();

    public String getAddress() {
        return this.address;
    }

    public String getAddressName() {
        return this.addressName;
    }

    public String getBase_price() {
        return this.base_price;
    }

    public String getBookingId() {
        return this.bookingId;
    }

    public CJREventPickupAddressInfo getBoxOffice() {
        return this.boxOffice;
    }

    public int getCashbackAmount() {
        return this.cashback_amount;
    }

    public String getCategory() {
        return this.category;
    }

    public String getCgst() {
        return this.cgst;
    }

    public String getCitySearched() {
        return this.citySearched;
    }

    public String getContact() {
        return this.contact;
    }

    public String getConvFee() {
        return this.convFee;
    }

    public int getCourier() {
        return this.courier;
    }

    public Integer getDelivery() {
        return this.delivery;
    }

    public CJREventTicketDeliveryAddress getDeliveryAddress() {
        return this.deliveryAddress;
    }

    public double getDeliveryCharge() {
        return this.delivery_charge;
    }

    public String getEmail() {
        return this.email;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public String getEntityCity() {
        return this.entityCity;
    }

    public String getEntityId() {
        return this.entityId;
    }

    public String getEntityName() {
        return this.entityName;
    }

    public String getEntityType() {
        return this.entityType;
    }

    public String getEventsCommission() {
        return this.eventsCommission;
    }

    public String getIgst() {
        return this.igst;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public List<CJRSelectedInsiderSeats> getInsiderSeats() {
        return this.insiderSeats;
    }

    public int getInsurance() {
        return this.insurance;
    }

    public ArrayList<CJRPrevalidateCartItemModel> getInsuranceItem() {
        return this.insuranceItem;
    }

    public ArrayList<CJRTaxInfo> getInsuranceTax() {
        return this.insuranceTax;
    }

    public ArrayList<CJRAddOnItemsForPrevalidate> getItems() {
        return this.items;
    }

    public String getKrishiKalyanCess() {
        return this.krishiKalyanCess;
    }

    public String getLatitude() {
        return this.latitude;
    }

    public String getLongitude() {
        return this.longitude;
    }

    public Integer getMerchantId() {
        return this.merchantId;
    }

    public String getNetInsuranceCgst() {
        return this.netInsuranceCgst;
    }

    public String getNetInsurancePremium() {
        return this.netInsurancePremium;
    }

    public String getNetInsuranceSgst() {
        return this.netInsuranceSgst;
    }

    public String getOtherTax() {
        return this.otherTax;
    }

    public ArrayList<ArrayList<EventsInputForm>> getPassenger() {
        return this.passenger;
    }

    public String getPgCharges() {
        return this.pgCharges;
    }

    public String getPincode() {
        return this.pincode;
    }

    public String getProductId() {
        return this.productId;
    }

    public String getPromoCode() {
        return this.promo_code;
    }

    public String getPromoDescription() {
        return this.promo_description;
    }

    public String getProviderId() {
        return this.providerId;
    }

    public String getProviderName() {
        return this.providerName;
    }

    public String getProvider_seat_id() {
        return this.providerSeatId;
    }

    public String getRequest_id() {
        return this.request_id;
    }

    public String getSac() {
        return this.sac;
    }

    public Integer getSeatMap() {
        return this.seatMap;
    }

    public String getServiceTax() {
        return this.serviceTax;
    }

    public String getSgst() {
        return this.sgst;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public String getSwachBharatCess() {
        return this.swachBharatCess;
    }

    public int getTicketCount() {
        return this.ticketCount;
    }

    public String getTotalCGST() {
        return this.totalCGST;
    }

    public String getTotalCommision() {
        return this.totalCommision;
    }

    public String getTotalConvFee() {
        return this.totalConvFee;
    }

    public String getTotalIGST() {
        return this.totalIGST;
    }

    public String getTotalInsurancePremium() {
        return this.totalInsurancePremium;
    }

    public String getTotalKrishiKalyanCess() {
        return this.totalKrishiKalyanCess;
    }

    public String getTotalPgCharges() {
        return this.totalPgCharges;
    }

    public String getTotalSGST() {
        return this.totalSGST;
    }

    public String getTotalServiceTax() {
        return this.totalServiceTax;
    }

    public String getTotalSwachBharatCess() {
        return this.totalSwachBharatCess;
    }

    public String getTotalTicketPrice() {
        return this.totalTicketPrice;
    }

    public String getTotalTicketTax() {
        return this.totalTicketTax;
    }

    public String getTotalconvFeeCGST() {
        return this.totalconvFeeCGST;
    }

    public String getTotalconvFeeSGST() {
        return this.totalconvFeeSGST;
    }

    public String getVertical() {
        return this.vertical;
    }

    public String getWid() {
        return this.wid;
    }

    public String getmPin() {
        return this.mPin;
    }

    public ArrayList<CJRInputSeatInfo> getseatInfo() {
        return this.seatInfo;
    }

    public void setAddress(String str) {
        this.address = str;
    }

    public void setAddressName(String str) {
        this.addressName = str;
    }

    public void setAge(int i10) {
        this.age = i10;
    }

    public void setBase_price(String str) {
        this.base_price = str;
    }

    public void setBookingId(String str) {
        this.bookingId = str;
    }

    public void setBoxOffice(CJREventPickupAddressInfo cJREventPickupAddressInfo) {
        this.boxOffice = cJREventPickupAddressInfo;
    }

    public void setCashbackAmount(int i10) {
        this.cashback_amount = i10;
    }

    public void setCategory(String str) {
        this.category = str;
    }

    public void setCgst(String str) {
        this.cgst = str;
    }

    public void setCityId(int i10) {
        this.city_id = i10;
    }

    public void setCitySearched(String str) {
        this.citySearched = str;
    }

    public void setClient_id(int i10) {
        this.client_id = i10;
    }

    public void setContact(String str) {
        this.contact = str;
    }

    public void setConvFee(String str) {
        this.convFee = str;
    }

    public void setCourier(int i10) {
        this.courier = i10;
    }

    public void setCustomer_id(String str) {
        this.customer_id = str;
    }

    public void setDelivery(Integer num) {
        this.delivery = num;
    }

    public void setDeliveryAddress(CJREventTicketDeliveryAddress cJREventTicketDeliveryAddress) {
        this.deliveryAddress = cJREventTicketDeliveryAddress;
    }

    public void setDeliveryCharge(double d10) {
        this.delivery_charge = d10;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setEmail_id(String str) {
        this.email_id = str;
    }

    public void setEndTime(String str) {
        this.endTime = str;
    }

    public void setEnd_date_time(String str) {
        this.end_date_time = str;
    }

    public void setEntityCity(String str) {
        this.entityCity = str;
    }

    public void setEntityId(String str) {
        this.entityId = str;
    }

    public void setEntityName(String str) {
        this.entityName = str;
    }

    public void setEntityType(String str) {
        this.entityType = str;
    }

    public void setEventsCommission(String str) {
        this.eventsCommission = str;
    }

    public void setFirstName(String str) {
        this.first_name = str;
    }

    public void setGender(String str) {
        this.gender = str;
    }

    public void setIgst(String str) {
        this.igst = str;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public void setInsiderSeats(List<CJRSelectedInsiderSeats> list) {
        this.insiderSeats = list;
    }

    public void setInsurance(int i10) {
        this.insurance = i10;
    }

    public void setInsuranceItem(ArrayList<CJRPrevalidateCartItemModel> arrayList) {
        this.insuranceItem = arrayList;
    }

    public void setInsuranceTax(ArrayList<CJRTaxInfo> arrayList) {
        this.insuranceTax = arrayList;
    }

    public void setInsurance_id(int i10) {
        this.insurance_id = i10;
    }

    public void setInsured_item_price(int i10) {
        this.insured_item_price = i10;
    }

    public void setItems(ArrayList<CJRAddOnItemsForPrevalidate> arrayList) {
        this.items = arrayList;
    }

    public void setKrishiKalyanCess(String str) {
        this.krishiKalyanCess = str;
    }

    public void setLatitude(String str) {
        this.latitude = str;
    }

    public void setLongitude(String str) {
        this.longitude = str;
    }

    public void setMax_claim_amount(int i10) {
        this.max_claim_amount = i10;
    }

    public void setMerchantId(Integer num) {
        this.merchantId = num;
    }

    public void setMobileNum(String str) {
        this.mobile_num = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNetInsuranceCgst(String str) {
        this.netInsuranceCgst = str;
    }

    public void setNetInsurancePremium(String str) {
        this.netInsurancePremium = str;
    }

    public void setNetInsuranceSgst(String str) {
        this.netInsuranceSgst = str;
    }

    public void setOtherTax(String str) {
        this.otherTax = str;
    }

    public void setPassenger(ArrayList<ArrayList<EventsInputForm>> arrayList) {
        this.passenger = arrayList;
    }

    public void setPassengerItem(ArrayList<EventsInputForm> arrayList) {
        this.passenger.add(arrayList);
    }

    public void setPgCharges(String str) {
        this.pgCharges = str;
    }

    public void setPincode(String str) {
        this.pincode = str;
    }

    public void setPremium(String str) {
        this.premium = str;
    }

    public void setProductId(String str) {
        this.productId = str;
    }

    public void setPromoCode(String str) {
        this.promo_code = str;
    }

    public void setPromoDescription(String str) {
        this.promo_description = str;
    }

    public void setProviderId(String str) {
        this.providerId = str;
    }

    public void setProviderName(String str) {
        this.providerName = str;
    }

    public void setProvider_seat_id(String str) {
        this.providerSeatId = str;
    }

    public void setRequestId(String str) {
        this.request_id = str;
    }

    public void setSac(String str) {
        this.sac = str;
    }

    public void setSeatMap(Integer num) {
        this.seatMap = num;
    }

    public void setSelectedInsiderSeat(List<CJRSelectedInsiderSeats> list) {
        this.insiderSeats = list;
    }

    public void setServiceTax(String str) {
        this.serviceTax = str;
    }

    public void setSgst(String str) {
        this.sgst = str;
    }

    public void setStartTime(String str) {
        this.startTime = str;
    }

    public void setStart_date_time(String str) {
        this.start_date_time = str;
    }

    public void setSwachBharatCess(String str) {
        this.swachBharatCess = str;
    }

    public void setTicketCount(int i10) {
        this.ticketCount = i10;
    }

    public void setTicket_id(String str) {
        this.ticket_id = str;
    }

    public void setTotalCGST(String str) {
        this.totalCGST = str;
    }

    public void setTotalCommision(String str) {
        this.totalCommision = str;
    }

    public void setTotalConvFee(String str) {
        this.totalConvFee = str;
    }

    public void setTotalIGST(String str) {
        this.totalIGST = str;
    }

    public void setTotalInsurancePremium(String str) {
        this.totalInsurancePremium = str;
    }

    public void setTotalKrishiKalyanCess(String str) {
        this.totalKrishiKalyanCess = str;
    }

    public void setTotalPgCharges(String str) {
        this.totalPgCharges = str;
    }

    public void setTotalSGST(String str) {
        this.totalSGST = str;
    }

    public void setTotalServiceTax(String str) {
        this.totalServiceTax = str;
    }

    public void setTotalSwachBharatCess(String str) {
        this.totalSwachBharatCess = str;
    }

    public void setTotalTicketPrice(String str) {
        this.totalTicketPrice = str;
    }

    public void setTotalTicketTax(String str) {
        this.totalTicketTax = str;
    }

    public void setTotalconvFeeCGST(String str) {
        this.totalconvFeeCGST = str;
    }

    public void setTotalconvFeeSGST(String str) {
        this.totalconvFeeSGST = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUserEmail(String str) {
        this.user_email = str;
    }

    public void setVertical(String str) {
        this.vertical = str;
    }

    public void setWid(String str) {
        this.wid = str;
    }

    public void setmPin(String str) {
        this.mPin = str;
    }

    public void setseatInfo(ArrayList<CJRInputSeatInfo> arrayList) {
        this.seatInfo = arrayList;
    }
}
