package com.jspider.dao;

import com.jspider.entity.AuditoriumEntity;

public interface AuditoriumDao {
    void addAuditorium(AuditoriumEntity auditoriumEntity);

    AuditoriumEntity getAuditorium(Long audiId);

    void updateAuditorium(Long audiId);

    void deleteAuditorium(Long audiId);
}
