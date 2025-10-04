package com.example.csv.repositories;

import com.example.csv.dto.CsvFile;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CsvFileRepository extends MongoRepository<CsvFile, String> {
}
