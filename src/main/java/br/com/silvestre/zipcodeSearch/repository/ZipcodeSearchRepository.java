package br.com.silvestre.zipcodeSearch.repository;

import br.com.silvestre.zipcodeSearch.model.entity.ZipcodeSearch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ZipcodeSearchRepository extends JpaRepository<ZipcodeSearch, Long> {

    //search ordered history
    List<ZipcodeSearch> findAllByOrderByRequestTimeDesc();


}
