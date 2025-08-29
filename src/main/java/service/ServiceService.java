package service;

import model.Service;
import repository.ServiceRepository;

import java.util.List;

public class ServiceService {
    private final ServiceRepository serviceRepository = new ServiceRepository();

    public boolean addService(Service service) {
        if (!serviceRepository.isExistName(service.getName())) {
            serviceRepository.add(service);
            return true;
        }
        return false;
    }

    public Service updateService(Long id, Service s) {
        if (serviceRepository.isExistName(s.getName())) {
            serviceRepository.update(id, s);
            return s;
        }
        return null;
    }

    public boolean deleteService(Long id) {
        serviceRepository.delete(id);
        return true;
    }

    public List<Service> getAllService() {
        return serviceRepository.getAll();
    }


    public Service findOneService(Long id) {
        return serviceRepository.findOne(id);
    }


}
