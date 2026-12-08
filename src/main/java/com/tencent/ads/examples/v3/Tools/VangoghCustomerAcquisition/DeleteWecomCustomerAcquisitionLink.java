package com.tencent.ads.examples.v3.Tools.VangoghCustomerAcquisition;

import com.tencent.ads.ApiContextConfig;
import com.tencent.ads.exception.TencentAdsResponseException;
import com.tencent.ads.exception.TencentAdsSDKException;
import com.tencent.ads.model.v3.*;
import com.tencent.ads.model.v3.WecomCustomerAcquisitionLinkDeleteRequest;
import com.tencent.ads.model.v3.WecomCustomerAcquisitionLinkDeleteResponse;
import com.tencent.ads.v3.TencentAds;

public class DeleteWecomCustomerAcquisitionLink {
  /** YOUR ACCESS TOKEN */
  public String ACCESS_TOKEN = "YOUR ACCESS TOKEN";

  /** TencentAds */
  public TencentAds tencentAds;

  public WecomCustomerAcquisitionLinkDeleteRequest data = null;

  public void init() {
    this.tencentAds = TencentAds.getInstance();
    this.tencentAds.init(
        new ApiContextConfig().accessToken(ACCESS_TOKEN).isDebug(true)); // debug==true 会打印请求详细信息

    this.buildParams();
  }

  public void buildParams() {}

  public WecomCustomerAcquisitionLinkDeleteResponse deleteWecomCustomerAcquisitionLink()
      throws Exception {
    WecomCustomerAcquisitionLinkDeleteResponse response =
        tencentAds.wecomCustomerAcquisitionLink().wecomCustomerAcquisitionLinkDelete(data);
    return response;
  }

  public static void main(String[] args) {
    try {
      DeleteWecomCustomerAcquisitionLink deleteWecomCustomerAcquisitionLink =
          new DeleteWecomCustomerAcquisitionLink();
      deleteWecomCustomerAcquisitionLink.init();
      WecomCustomerAcquisitionLinkDeleteResponse response =
          deleteWecomCustomerAcquisitionLink.deleteWecomCustomerAcquisitionLink();
    } catch (TencentAdsResponseException e) {
      e.printStackTrace();
    } catch (TencentAdsSDKException e) {
      e.printStackTrace();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
