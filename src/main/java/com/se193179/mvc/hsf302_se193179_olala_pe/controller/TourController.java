package com.se193179.mvc.hsf302_se193179_olala_pe.controller;

import com.se193179.mvc.hsf302_se193179_olala_pe.dto.TourDto;
import com.se193179.mvc.hsf302_se193179_olala_pe.entity.Tour;
import com.se193179.mvc.hsf302_se193179_olala_pe.service.TourService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tour")
public class TourController {
    @Autowired
    private TourService tourService;
    @GetMapping()
    public String list(@RequestParam(name = "keyw", required = false, defaultValue = "") String keyw,
                       Model model) {
        model.addAttribute("tours", tourService.searchTour(keyw));
        model.addAttribute("yourkeyword", keyw);
        return "tour";
    }


    // đống này là create
    @GetMapping("/tour-add")
    public String create(Model model) {
        model.addAttribute("objXHTMl", new TourDto());
        return "tour-add";
    }
    @PostMapping("/tour-add")
    public String saveCreate(@Valid @ModelAttribute("objXHTMl") TourDto x,
                             BindingResult bindingResult,
                             Model model) {

        if (bindingResult.hasFieldErrors("price")) {
            FieldError fe = bindingResult.getFieldError("price");
            if (fe != null && fe.isBindingFailure()) {
                bindingResult.rejectValue("price", "typeMismatch.price",
                        "Price must be a valid number");
            }
        }
        if (x.getTourName() != null && !bindingResult.hasFieldErrors("tourName")
                && tourService.isTourExists(x.getTourName())) {
            bindingResult.rejectValue("tour", "duplicate", "This tour already exists");
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("objXHTMl", x);
            return "tour-add";
        }
        tourService.CreateTour(x);

        return "redirect:/tour";

    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id) {
        tourService.deleteTour(id);
        return "redirect:/tour";
    }
    @GetMapping("/{id}")
    public String detail(@PathVariable("id") Integer id, Model model) {
        model.addAttribute("selectedOne", tourService.getTourByIdView(id));
        return "tour-view";
    }




    @GetMapping("/update/{id}")
    public String update(@PathVariable("id") Integer id, Model model) {
        model.addAttribute("objXHTMl", tourService.getTourByIdView(id));
        return "tour-update";
    }

    @PostMapping("/update")
    public String update(@Valid @ModelAttribute("objXHTMl") TourDto x,
                         BindingResult bindingResult,
                         Model model) {

        if (bindingResult.hasFieldErrors("price")) {
            FieldError fe = bindingResult.getFieldError("price");
            if (fe != null && fe.isBindingFailure()) {
                bindingResult.rejectValue("price", "typeMismatch.price",
                        "Price must be a valid number");
            }
        }
        if (x.getTourName() != null && !bindingResult.hasFieldErrors("tourName")
                && tourService.isTourExistsForUpdate(x.getTourName(), x.getId())) {
            bindingResult.rejectValue("tourName", "duplicate", "This tour already exists");
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("objXHTMl", x);
            return "tour-update";
        }
        tourService.updateTour(x);

        return "redirect:/tour";
    }




}
