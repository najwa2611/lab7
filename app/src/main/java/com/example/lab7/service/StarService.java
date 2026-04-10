package com.example.lab7.service;

import com.example.lab7.beans.Star;
import com.example.lab7.dao.IDao;
import java.util.ArrayList;
import java.util.List;

public class StarService implements IDao<Star> {
    private List<Star> stars;
    private static StarService instance;

    private StarService() {
        stars = new ArrayList<>();
        stars.add(new Star("Latefa Ahrrare", "https://tse1.mm.bing.net/th/id/OIP.6JwEDtspM5mXXIty82ItFQHaE8?rs=1&pid=ImgDetMain&o=7&rm=3", 4.5f));
        stars.add(new Star("Rachid El Ouali", "https://www.arte-mare.corsica/wp-content/uploads/2023/09/Rachid-El-Ouali-1-e1695718312215-920x692.jpg", 4.8f));
        stars.add(new Star("Mouna Fettou", "https://tse1.mm.bing.net/th/id/OIP.ExplCr9qityheQRSwKqmaQHaIy?rs=1&pid=ImgDetMain&o=7&rm=3", 4.2f));
        stars.add(new Star("Said Taghmaoui", "https://tse4.mm.bing.net/th/id/OIP.iEXlQWhB7x0CVx-ntgqJTwHaLH?rs=1&pid=ImgDetMain&o=7&rm=3", 5.0f));
        stars.add(new Star("Nisrin Erradi", "https://tse2.mm.bing.net/th/id/OIP.ZzL7tVuPrK-3U586nzV8_QAAAA?rs=1&pid=ImgDetMain&o=7&rm=3", 4.6f));
        stars.add(new Star("Hicham Bahloul", "https://tse3.mm.bing.net/th/id/OIP.zfL7F2LFN9N2_kuRhU1toQHaDx?rs=1&pid=ImgDetMain&o=7&rm=3", 4.1f));
        stars.add(new Star("Fatym Layachi", "https://th.bing.com/th/id/OIP.msdNDJvY25GcSv88mHbnSAAAAA?o=7rm=3&rs=1&pid=ImgDetMain&o=7&rm=3", 4.3f));
        stars.add(new Star("Amine Ennaji", "https://tse1.mm.bing.net/th/id/OIP.BafNtWhQY9tNMcra27uIXgHaE8?rs=1&pid=ImgDetMain&o=7&rm=3", 4.7f));
        stars.add(new Star("Sanaa Akroud", "https://tse4.mm.bing.net/th/id/OIP.LwSW3axj9mmthf3jkvK28QHaEo?rs=1&pid=ImgDetMain&o=7&rm=3", 4.5f));
        stars.add(new Star("Rafik Boubker", "https://tse1.mm.bing.net/th/id/OIP.1aMWUiubT-KDM5-z_CRtdwHaLH?rs=1&pid=ImgDetMain&o=7&rm=3", 4.4f));
        stars.add(new Star("Samia Akariou", "https://www.famousbirthdays.com/faces/akariou-samia-image.jpg", 3.9f));
        stars.add(new Star("Assaad Bouab", "https://www.e-taqafa.ma/sites/default/files/field/image/couverture/assad_bouab.jpg", 4.6f));
        stars.add(new Star("Noura Skalli", "https://femmesdumaroc.com/wp-content/uploads/2024/03/nora-skalli-fdm.jpg", 4.7f));
        stars.add(new Star("Tarik Boukhari", "https://m.media-amazon.com/images/M/MV5BOWViYmI1OTYtMmRkMi00NzlkLWJhMTAtN2NlNDY3ZWNlYmM5XkEyXkFqcGc@._V1_.jpg", 4.0f));
        stars.add(new Star("Salwa Zarhane", "https://tse3.mm.bing.net/th/id/OIP.whR84khrfvlme_OEgPISCQAAAA?rs=1&pid=ImgDetMain&o=7&rm=3", 3.5f));
        stars.add(new Star("Youness Bouab", "https://fr.web.img6.acsta.net/pictures/22/08/31/17/14/3356688.jpg", 4.2f));
        stars.add(new Star("meryem zaaimi", "https://tse1.mm.bing.net/th/id/OIP._DIwKWHiyjupX_fbes438wHaEy?rs=1&pid=ImgDetMain&o=7&rm=3", 4.8f));
        stars.add(new Star("Driss Roukhe", "https://media.gettyimages.com/id/460391584/photo/14th-marrakech-international-film-festival.jpg?s=594x594&w=gi&k=20&c=nFfyxgglMw7zpInbEi_iM70wnoXQ3F5xtTzdyfsnRxM=", 4.5f));
        stars.add(new Star("Meryem Touzani", "https://th.bing.com/th/id/OIP.TQF78-zIVN0UrnLVId0Z_QHaE8?o=7rm=3&rs=1&pid=ImgDetMain&o=7&rm=3", 4.9f));
        stars.add(new Star("Nasser Akabab", "https://tse1.mm.bing.net/th/id/OIP.gMbee-rZ2P0Ud33ER8EqIwHaJN?rs=1&pid=ImgDetMain&o=7&rm=3", 4.3f));
    }

    public static StarService getInstance() {
        if (instance == null) instance = new StarService();
        return instance;
    }

    @Override
    public boolean create(Star o) {
        return stars.add(o);
    }

    @Override
    public boolean update(Star o) {
        for (Star s : stars) {
            if (s.getId() == o.getId()) {
                s.setImg(o.getImg());
                s.setStar(o.getStar()); // Note (float)
                // Comme s.setName n'existe pas, on ne peut pas mettre à jour le nom ici
                // à moins d'ajouter s.setName dans beans/Star.java
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean delete(Star o) {
        return stars.remove(o);
    }

    @Override
    public Star findById(int id) {
        for (Star s : stars) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    @Override
    public List<Star> findAll() {
        return stars;
    }
}