package com.example.EduTech.service;
import com.example.EduTech.model.noti;
import com.example.EduTech.repository.notiRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class notiService {
    @Autowired
    private notiRepository notiRepository;

    public List<noti> getNotis() {
        return notiRepository.findAll();
    }

    public noti saveNoti(noti noti) {
        return notiRepository.save(noti);
    }

    public noti updateNoti(noti noti) {
        return notiRepository.save(noti);
    }

    public int totalNoti(){
        return (int) notiRepository.count();
    }

    public String deleteNoti(int id){
        notiRepository.deleteById(id);
        return "Notificaion eliminada";  
    }

    public int totalNotiV2(){
        return (int) notiRepository.count();
    }
}
