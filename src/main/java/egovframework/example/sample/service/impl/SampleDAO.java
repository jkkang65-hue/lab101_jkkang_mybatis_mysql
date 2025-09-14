package egovframework.example.sample.service.impl;

import java.util.List;

import org.springframework.stereotype.Repository;

import egovframework.example.sample.service.SampleDefaultVO;
import egovframework.rte.psl.dataaccess.EgovAbstractDAO;

// DAO에는 @Repository를 붙인다.
@Repository("sampleDAO")
public class SampleDAO extends EgovAbstractDAO {

	public List<?> selectSampleList(SampleDefaultVO searchVO) throws Exception {
		
		return list("sampleDAO.selectSampleList", searchVO);
	}
	
	public int selectSampleListTotCnt(SampleDefaultVO searchVO) {
	
		return (Integer)select("sampleDAO.selectSampleListTotCnt", searchVO);
	}
}
