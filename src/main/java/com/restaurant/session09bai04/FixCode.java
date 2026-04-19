package com.restaurant.session09bai04;

public class FixCode {
}
/*
@Controller
@RequestMapping("/register")
@SessionAttributes("sellerForm")
public class SellerController {

    // MODEL KHỞI TẠO
    @ModelAttribute("sellerForm")
    public SellerForm initForm() {
        return new SellerForm();
    }
    // STEP 1 - THÔNG TIN CÁ NHÂN
    @GetMapping("/step1")
    public String step1() {
        return "step1";
    }

    @PostMapping("/step1")
    public String handleStep1(
            @ModelAttribute("sellerForm") SellerForm form,
            @RequestParam String fullName,
            @RequestParam String email
    ) {
        form.setFullName(fullName);
        form.setEmail(email);

        return "redirect:/register/step2";
    }

    // STEP 2 - THÔNG TIN SHOP
    @GetMapping("/step2")
    public String step2() {
        return "step2";
    }

    @PostMapping("/step2")
    public String handleStep2(
            @ModelAttribute("sellerForm") SellerForm form,
            @RequestParam String shopName,
            @RequestParam String address
    ) {
        form.setShopName(shopName);
        form.setAddress(address);

        return "redirect:/register/step3";
    }

    // STEP 3 - XÁC NHẬN
    @GetMapping("/step3")
    public String step3(@ModelAttribute("sellerForm") SellerForm form, Model model) {
        model.addAttribute("form", form);
        return "step3";
    }

    @PostMapping("/complete")
    public String complete(
            @ModelAttribute("sellerForm") SellerForm form,
            SessionStatus sessionStatus
    ) {
        //GIẢ LẬP LƯU DATABASE
        System.out.println("Lưu DB: " + form);

        //  QUAN TRỌNG: XÓA SESSION
        sessionStatus.setComplete();

        return "redirect:/success";
    }
}


// =======================
// DTO FORM
// =======================
class SellerForm {
    private String fullName;
    private String email;
    private String shopName;
    private String address;

    // Getter & Setter
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getShopName() { return shopName; }
    public void setShopName(String shopName) { this.shopName = shopName; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    @Override
    public String toString() {
        return fullName + " - " + email + " - " + shopName + " - " + address;
    }
}
 */
