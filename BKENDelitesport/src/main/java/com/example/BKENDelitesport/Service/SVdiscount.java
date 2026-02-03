    package com.example.BKENDelitesport.Service;

    import com.example.BKENDelitesport.Enums.ENdiscount;
    import com.example.BKENDelitesport.Model.Discount;
    import com.example.BKENDelitesport.Repo.RPdiscount;
    import com.example.BKENDelitesport.dto.ReqMNGdiscount;
    import com.example.BKENDelitesport.dto.ResMNGdiscount;
    import lombok.RequiredArgsConstructor;
    import org.springframework.stereotype.Service;

    import java.util.List;

    @Service
    @RequiredArgsConstructor
    public class SVdiscount {

        private final RPdiscount discountRepository;

        public List<ResMNGdiscount> getAll() {
            return discountRepository.findAll().stream().map(d ->
                    new ResMNGdiscount(
                            d.getId(),
                            d.getCode(),
                            d.getName(),
                            d.getDescription(),
                            d.getDiscount_type().name(),
                            d.getDiscountValue(),
                            d.getStartDate(),
                            d.getEndDate(),
                            d.isActive()
                    )
            ).toList();
        }


        public Discount create(ReqMNGdiscount req) {
            Discount d = new Discount();
            map(req, d);
            return discountRepository.save(d);
        }

        public Discount update(Long id, ReqMNGdiscount req) {
            Discount d = discountRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Discount not found"));

            map(req, d);
            return discountRepository.save(d);
        }

        public void delete(Long id) {
            discountRepository.deleteById(id);
        }

        private void map(ReqMNGdiscount req, Discount d) {
            d.setCode(req.getCode());
            d.setName(req.getName());
            d.setDescription(req.getDescription());
            d.setDiscount_type(ENdiscount.valueOf(req.getDiscountType()));
            d.setDiscountValue(req.getDiscountValue());
            d.setStartDate(req.getStartDate());
            d.setEndDate(req.getEndDate());
            d.setActive(req.getIsActive());
        }
    }
