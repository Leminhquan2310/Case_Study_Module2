package controller;

import model.Service;
import service.ServiceService;

import java.util.List;

public class ServiceController {
    ServiceService serviceService = new ServiceService();

    public boolean addService(Service s) {
        return serviceService.addService(s);
    }

    public Service updateService(Long id, Service s) {
        return serviceService.updateService(id, s);
    }


    public boolean deleteService(Long id) {
        return serviceService.deleteService(id);
    }


    public List<Service> getAllService() {
        return serviceService.getAllService();
    }


    public Service findOneService(Long id) {
        return serviceService.findOneService(id);
    }


}
