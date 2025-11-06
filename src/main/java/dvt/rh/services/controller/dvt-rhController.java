package dvt-rh.services.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
import dvt-rh.services.domain.dvt-rh;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class dvt-rhController {

    private final Logger LOG = LoggerFactory.getLogger(dvt-rhController.class);
    private final List<dvt-rh> objs = new ArrayList<>();

    @GetMapping
    public List<dvt-rh> findAll() {
        return objs;
    }

    @GetMapping("/{id}")
    public dvt-rh findById(@PathVariable("id") Long id) {
        dvt-rh obj = objs.stream().filter(it -> it.getId().equals(id))
                .findFirst()
                .orElseThrow();
        LOG.info("Found: {}", obj.getId());
        return obj;
    }

    @PostMapping
    public dvt-rh add(@RequestBody dvt-rh obj) {
        obj.setId((long) (objs.size() + 1));
        LOG.info("Added: {}", obj);
        objs.add(obj);
        return obj;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id) {
        dvt-rh obj = objs.stream().filter(it -> it.getId().equals(id)).findFirst().orElseThrow();
        objs.remove(obj);
        LOG.info("Removed: {}", id);
    }

    @PutMapping
    public void update(@RequestBody dvt-rh obj) {
        dvt-rh objTmp = objs.stream()
                .filter(it -> it.getId().equals(obj.getId()))
                .findFirst()
                .orElseThrow();
        objs.set(objs.indexOf(objTmp), obj);
        LOG.info("Updated: {}", obj.getId());
    }

}