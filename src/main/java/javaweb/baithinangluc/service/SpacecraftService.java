package javaweb.baithinangluc.service;

import javaweb.baithinangluc.entity.Spacecraft;
import javaweb.baithinangluc.repository.SpacecraftRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SpacecraftService {
    private final SpacecraftRepository spacecraftRepository;

    public List<Spacecraft> findAll(){
        return spacecraftRepository.findAll();
    }
    public Spacecraft findById(Long id){
        return spacecraftRepository.findById(id).orElse(null);
    }
    public Spacecraft save(Spacecraft spacecraft){
        return spacecraftRepository.save(spacecraft);
    }
    public void deleteById(Long id){
        spacecraftRepository.deleteById(id);
    }
    public long count{
        return spacecraftRepository.count();
    }
}
