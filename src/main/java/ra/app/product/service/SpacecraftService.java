package ra.app.product.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import ra.app.product.model.entity.Spacecraft;
import ra.app.product.repository.SpacecraftRepository;

import java.time.LocalDate;
import java.util.Random;

@Service
public class SpacecraftService {
	@Autowired
	private SpacecraftRepository repo;
	public Page<Spacecraft> getAll(int page) {
		return repo.findAll(PageRequest.of(page, 5));
	}
	public Page<Spacecraft> search(String keyword, int page) {
		return repo.findByNameContainingIgnoreCaseOrManufacturerContainingIgnoreCase(keyword, keyword, PageRequest.of(page, 5));
	}
	public Spacecraft save(Spacecraft spacecraft) {
		return repo.save(spacecraft);
	}
	public Spacecraft getById(Long id) {
		return repo.findById(id).orElse(null);
	}
	public void delete(Long id){
		repo.deleteById(id);
	}
	public void initData(){
		repo.deleteAll();
		String[] manufacturers = {"NASA","SpaceX","ESA","Roscosmos","ISR0"};
		Random random = new Random();
		for(int i=1;i<=50;i++){
			Spacecraft spacecraft = new Spacecraft();
			spacecraft.setName("Spacecraft "+i);
			spacecraft.setManufacturer(manufacturers[random.nextInt(0,manufacturers.length)]);
			spacecraft.setLaunchDate(LocalDate.now().minusDays(random.nextInt(0,365*10)));
			repo.save(spacecraft);
		}
	}
}
